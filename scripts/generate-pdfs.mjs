// Generates the presentation material as PDF for each class, from:
//   levels/<level>/<module>/guide.md      → slides to project
//   levels/<level>/<module>/presenter.md  → notes for whoever teaches the class (at the end of the PDF)
// and the academy's executive presentation (docs/executive-presentation.html).
//
// Usage:
//   npm run pdfs                 # everything
//   npm run pdfs -- m1.3 m2.10   # only the modules whose folder contains those strings
//   npm run pdfs -- executive    # only the executive presentation
//
// The PDFs are written to presenter-material/. Requires Playwright's Chromium
// (npx playwright install chromium).

import { readFileSync, readdirSync, existsSync, mkdirSync, statSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join, resolve, basename } from 'node:path';
import { pathToFileURL } from 'node:url';
import { chromium } from '@playwright/test';
import { marked } from 'marked';

const root = resolve(import.meta.dirname, '..');
const output = join(root, 'presenter-material');
const filters = process.argv.slice(2);

const LEVELS = {
  // Level colors from the AQUA palette (assets/brand/README.md)
  'level-0': { name: 'Level 0 · Foundations', color: '#00828E' },
  'level-1': { name: 'Level 1 · Beginner', color: '#0058AB' },
  'level-2': { name: 'Level 2 · Intermediate', color: '#1DB8F2' },
  'level-3': { name: 'Level 3 · Advanced', color: '#BE4D00' },
  'level-4': { name: 'Level 4 · Expert', color: '#8F3237' },
};

const escapeHtml = (t) => String(t).replace(/[&<>"]/g, (c) => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;' })[c]);
const inline = (t) => marked.parseInline(t ?? '');
const html = (tokens) => marked.parser(tokens);

// ---------------------------------------------------------------- reading the guide

function sections(markdown) {
  const tokens = marked.lexer(markdown);
  const title = tokens.find((t) => t.type === 'heading' && t.depth === 1)?.text ?? 'Class';
  const list = [];
  let current = null;
  for (const t of tokens) {
    if (t.type === 'heading' && t.depth === 1) continue;
    if (t.type === 'heading' && t.depth === 2) {
      current = { title: t.text, tokens: [] };
      list.push(current);
    } else if (current && t.type !== 'space') {
      current.tokens.push(t);
    }
  }
  return { title, sections: list };
}

/** Approximate weight of a block in slide "lines". */
function weight(t) {
  if (t.type === 'code') return t.text.split('\n').length + 1.5;
  if (t.type === 'table') return t.rows.length * 1.3 + 2;
  if (t.type === 'list') return t.items.reduce((s, i) => s + Math.ceil(i.text.length / 95), 0) + 0.5;
  if (t.type === 'heading') return 1.5;
  return Math.ceil((t.text ?? t.raw ?? '').length / 95) + 0.5;
}

/** Splits a section into slides that fit on screen. */
function chunk(tokens, max = 15) {
  const expanded = [];
  for (const t of tokens) {
    // A very long code block is split across several slides.
    if (t.type === 'code' && t.text.split('\n').length > 20) {
      const lines = t.text.split('\n');
      for (let i = 0; i < lines.length; i += 18) {
        expanded.push({ ...t, text: lines.slice(i, i + 18).join('\n'), raw: '' });
      }
    } else if (t.type === 'list' && t.items.length > 6) {
      for (let i = 0; i < t.items.length; i += 5) {
        expanded.push({ ...t, items: t.items.slice(i, i + 5), start: (t.start || 1) + i });
      }
    } else {
      expanded.push(t);
    }
  }
  const groups = [];
  let group = [];
  let sum = 0;
  for (const t of expanded) {
    const w = weight(t);
    const isBigBlock = t.type === 'code' || t.type === 'table';
    if (group.length && (sum + w > max || (isBigBlock && sum > 5))) {
      groups.push(group);
      group = [];
      sum = 0;
    }
    group.push(t);
    sum += w;
  }
  if (group.length) groups.push(group);
  // If a group ends in a bullet that introduces the next block ("Example:"), move it to the next group.
  for (let i = 0; i < groups.length - 1; i++) {
    const last = groups[i].at(-1);
    const item = last.type === 'list' ? last.items.at(-1) : null;
    if (item && /:\s*\**\s*$/.test(item.text)) {
      const intro = marked.lexer(item.text)[0];
      if (last.items.length === 1) groups[i].pop();
      else groups[i][groups[i].length - 1] = { ...last, items: last.items.slice(0, -1) };
      groups[i + 1].unshift(intro);
    }
  }
  // If a group ends in a short paragraph that introduces the next block, move it.
  for (let i = 0; i < groups.length - 1; i++) {
    const last = groups[i].at(-1);
    if (groups[i].length > 1 && last.type === 'paragraph' && /:\s*\**\s*$/.test(last.text)) {
      groups[i + 1].unshift(groups[i].pop());
    }
  }
  return groups;
}

// Fixed format of the Level 4 workshops (see levels/level-4/README.md).
const WORKSHOP_AGENDA = [
  { time: '30 min', topic: 'Presentation: the problem and 2 or 3 frameworks to think about it' },
  { time: '60 min', topic: 'Group case on a real situation from a participant' },
  { time: '45 min', topic: 'Presentation and peer critique' },
  { time: '45 min', topic: 'Kick-off of the individual deliverable' },
];

function agendaList(rows) {
  return `<ol class="agenda">${rows
    .map((r) => `<li><span class="minutes">${escapeHtml(r.time)}</span><span class="topic">${inline(r.topic)}</span></li>`)
    .join('')}</ol>`;
}

const isAgendaTable = (t) => t.type === 'table' && /^time/i.test(t.header[0]?.text ?? '');

function agendaTable(section) {
  const table = section.tokens.find(isAgendaTable);
  if (!table) return '';
  return agendaList(table.rows.map((r) => ({ time: r[0].text, topic: r[1]?.text ?? '' })));
}

// ---------------------------------------------------------------- building the slides

function slide({ cls = '', label = '', title = '', body = '' }) {
  return `<section class="slide ${cls}">
    <header>${label ? `<span class="label">${escapeHtml(label)}</span>` : ''}<h2>${inline(title)}</h2></header>
    <div class="content">${body}</div>
    <footer><span class="module-footer"></span><span class="number"></span></footer>
  </section>`;
}

function buildClass(guidePath, level) {
  const guide = sections(readFileSync(guidePath, 'utf8'));
  const presenterPath = join(guidePath, '..', 'presenter.md');
  const presenter = existsSync(presenterPath) ? readFileSync(presenterPath, 'utf8') : '';
  const [code, ...rest] = guide.title.split(' ');
  const hours = guide.title.match(/\(([^)]+)\)\s*$/)?.[1] ?? '';
  const name = rest.join(' ').replace(/\s*\([^)]*\)\s*$/, '');

  const parts = [];
  parts.push(`<section class="slide cover">
    <div class="cover-level">${escapeHtml(LEVELS[level].name)}</div>
    <div class="cover-code">${escapeHtml(code)}</div>
    <h1>${escapeHtml(name)}</h1>
    ${hours ? `<div class="cover-hours">${escapeHtml(hours)} in total</div>` : ''}
    <div class="cover-footer">Testing Practice · Test Automation Academy · Presentation material</div>
  </section>`);

  const isWorkshop = level === 'level-4';
  const instructorNotes = [];
  const slides = [];
  for (const s of guide.sections) {
    const t = s.title.toLowerCase();
    if (t.startsWith('for the instructor')) {
      instructorNotes.push(html(s.tokens));
      continue;
    }
    if (t.startsWith('objective')) {
      slides.push(slide({ cls: 'objective', label: isWorkshop ? 'Workshop objective' : 'Class objective', title: name, body: `<div class="statement">${html(s.tokens)}</div>` }));
      if (isWorkshop) slides.push(slide({ label: 'Agenda · 3 h', title: 'How we will work today', body: agendaList(WORKSHOP_AGENDA) }));
      continue;
    }
    if (t.startsWith('live session') || t.startsWith('presentation')) {
      const duration = s.title.match(/\(([^)]+)\)/)?.[1] ?? '';
      const agenda = agendaTable(s);
      if (agenda) {
        slides.push(slide({ label: `Agenda · ${duration}`, title: 'What we will cover today', body: agenda }));
        const remaining = s.tokens.filter((x) => !isAgendaTable(x));
        if (remaining.length) chunk(remaining).forEach((g) => slides.push(slide({ label: s.title, title: 'Live session', body: html(g) })));
        continue;
      }
    }
    if (t.startsWith('review questions')) {
      slides.push(slide({ cls: 'questions', label: s.title.replace(/^Review questions\s*/i, '').replace(/[()]/g, '') || 'To wrap up', title: 'Review questions', body: html(s.tokens) }));
      continue;
    }
    if (t.startsWith('deliverable template')) {
      // In the Level 4 workshops the full template goes in the notes; on screen it is only introduced.
      const templateCode = s.tokens.find((x) => x.type === 'code');
      const headings = templateCode ? [...templateCode.text.matchAll(/^## (.+)$/gm)].map((m) => m[1]) : [];
      const others = s.tokens.filter((x) => x.type !== 'code');
      slides.push(slide({
        label: 'Deliverable',
        title: s.title.replace(/^Deliverable template:\s*/i, '').replace(/^./, (c) => c.toUpperCase()),
        body: `<p>The full template is in the workshop guide and at the end of this PDF. Sections:</p><ul class="columns">${headings.map((x) => `<li>${escapeHtml(x)}</li>`).join('')}</ul>${html(others)}`,
      }));
      if (templateCode) instructorNotes.push(`<h3>Deliverable template</h3><pre><code>${escapeHtml(templateCode.text)}</code></pre>`);
      continue;
    }
    if (t.startsWith('presentation')) {
      chunk(s.tokens).forEach((g, i, all) => slides.push(slide({ label: all.length > 1 ? `Presentation · ${i + 1}/${all.length}` : 'Presentation', title: name, body: html(g) })));
      continue;
    }
    const label = t.startsWith('lab') || t.startsWith('activity') || t.startsWith('case') ? 'Practice' : t.startsWith('project') ? 'Project' : 'Concepts';
    const title = t.startsWith('key concepts') ? name : s.title;
    const groups = chunk(s.tokens);
    groups.forEach((g, i) =>
      slides.push(slide({
        cls: label === 'Practice' ? 'practice' : '',
        label: groups.length > 1 ? `${label} · ${i + 1}/${groups.length}` : label,
        title,
        body: html(g),
      })),
    );
  }
  parts.push(...slides);
  parts.push(`<section class="slide closing"><h1>Questions?</h1><p>${isWorkshop ? 'Workshop material' : 'Lab'} in the repo: <code>${escapeHtml(guidePath.replace(root + '/', '').replace(/guide\.md$/, ''))}</code></p></section>`);

  const notes = `<section class="notes">
    <div class="notes-title"><span class="label">Presenter only</span><h1>Notes for teaching ${escapeHtml(code)}</h1><p>${escapeHtml(name)} · ${escapeHtml(LEVELS[level].name)}</p></div>
    ${presenter ? marked.parse(presenter.replace(/^# .*\n/, '')) : '<p><em>This module does not have presenter notes yet (presenter.md).</em></p>'}
    ${instructorNotes.length ? `<h2>Notes from the guide</h2>${instructorNotes.join('')}` : ''}
  </section>`;

  return {
    file: join(output, level, `${basename(join(guidePath, '..'))}.pdf`),
    footer: `${code} · ${name}`,
    color: LEVELS[level].color,
    body: parts.join('\n') + notes,
  };
}

// ---------------------------------------------------------------- render

const BRAND_DIR = join(root, 'assets', 'brand');
const STYLES = readFileSync(join(BRAND_DIR, 'brand.css'), 'utf8') + readFileSync(join(root, 'scripts', 'pdf-styles.css'), 'utf8');

function document_({ body, footer, color }) {
  // <base> makes the fonts and images of assets/brand/ load from the temporary HTML file.
  return `<!doctype html><html lang="en"><head><meta charset="utf-8">
  <base href="${pathToFileURL(BRAND_DIR + '/').href}">
  <style>:root{--accent:${color}}${STYLES}</style></head>
  <body data-footer="${escapeHtml(footer)}">${body}</body></html>`;
}

/** In the browser: numbers the slides, sets the footer and shrinks the text of slides that overflow. */
function fitSlides() {
  const slides = [...document.querySelectorAll('.slide')];
  slides.forEach((s, i) => {
    const footer = s.querySelector('.module-footer');
    if (footer) footer.textContent = document.body.dataset.footer;
    const number = s.querySelector('.number');
    if (number) number.textContent = `${i + 1}`;
    const content = s.querySelector('.content');
    if (!content) return;
    let scale = 1;
    while (content.scrollHeight > content.clientHeight + 1 && scale > 0.55) {
      scale -= 0.04;
      content.style.fontSize = `${scale}em`;
    }
  });
}

async function print(browser, { file, content, url }) {
  const page = await browser.newPage({ viewport: { width: 1280, height: 720 } });
  if (!url) {
    // Written to a file (not setContent) so the browser may load the local fonts and images.
    const tmp = join(tmpdir(), `academy-pdf-${process.pid}.html`);
    writeFileSync(tmp, content);
    url = pathToFileURL(tmp).href;
  }
  await page.goto(url, { waitUntil: 'load' });
  await page.evaluate(() => document.fonts.ready);
  await page.evaluate(fitSlides);
  mkdirSync(join(file, '..'), { recursive: true });
  await page.pdf({ path: file, width: '1280px', height: '720px', printBackground: true, preferCSSPageSize: true });
  await page.close();
}

const browser = await chromium.launch();
let generated = 0;

const executiveOnly = filters.length === 1 && filters[0] === 'executive';
if (!executiveOnly) {
  for (const level of Object.keys(LEVELS)) {
    const levelDir = join(root, 'levels', level);
    for (const module of readdirSync(levelDir).sort((a, b) => a.localeCompare(b, 'en', { numeric: true }))) {
      const guidePath = join(levelDir, module, 'guide.md');
      if (!statSync(join(levelDir, module)).isDirectory() || !existsSync(guidePath)) continue;
      if (filters.length && !filters.some((f) => module.includes(f))) continue;
      const cls = buildClass(guidePath, level);
      await print(browser, { file: cls.file, content: document_(cls) });
      generated++;
      console.log(`✓ ${cls.file.replace(root + '/', '')}`);
    }
  }
}

if (!filters.length || filters.includes('executive')) {
  const file = join(output, 'academy-executive-presentation.pdf');
  await print(browser, { file, url: pathToFileURL(join(root, 'docs', 'executive-presentation.html')).href });
  generated++;
  console.log(`✓ ${file.replace(root + '/', '')}`);
}

await browser.close();
console.log(`\n${generated} PDFs generated in presenter-material/`);
