// Checks that the reference solutions pass every test.
// Copies the repo to a temporary system folder, puts each solution.ts in place of its exercise.ts,
// each solution.spec.ts in place of its lab.spec.ts and each X.solution.ts in place of X.ts,
// and runs Playwright there.
// Usage: npm run verify-solutions  (accepts extra Playwright arguments)

import { cpSync, readdirSync, statSync, symlinkSync, copyFileSync, mkdtempSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join, resolve } from 'node:path';
import { spawnSync } from 'node:child_process';

const root = resolve(import.meta.dirname, '..');
const target = mkdtempSync(join(tmpdir(), 'academy-solutions-'));
const IGNORE = new Set(['node_modules', '.git', '.tmp-verification', 'test-results', 'playwright-report']);

for (const name of readdirSync(root)) {
  if (IGNORE.has(name)) continue;
  cpSync(join(root, name), join(target, name), { recursive: true });
}
symlinkSync(join(root, 'node_modules'), join(target, 'node_modules'), 'dir');

let replaced = 0;
function walk(dir) {
  for (const name of readdirSync(dir)) {
    const path = join(dir, name);
    if (statSync(path).isDirectory()) {
      walk(path);
    } else if (name === 'solution.ts') {
      copyFileSync(path, join(dir, 'exercise.ts'));
      replaced++;
    } else if (name === 'solution.spec.ts') {
      copyFileSync(path, join(dir, 'lab.spec.ts'));
      replaced++;
    } else if (name.endsWith('.solution.ts')) {
      copyFileSync(path, join(dir, name.replace(/\.solution\.ts$/, '.ts')));
      replaced++;
    }
  }
}
walk(join(target, 'playwright-ts'));
console.log(`Solutions applied: ${replaced}`);

const result = spawnSync('npx', ['playwright', 'test', '--reporter=list', ...process.argv.slice(2)], {
  cwd: target,
  stdio: 'inherit',
  env: { ...process.env, PORT: process.env.PORT ?? '3100' },
});
console.log(`\nTemporary copy used: ${target}`);
process.exit(result.status ?? 1);
