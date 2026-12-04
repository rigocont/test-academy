// Checks that the reference solutions of the Selenium + Java track pass every test.
// Copies app/ and selenium-java/ to a temporary system folder, lays selenium-java/solutions/src
// over selenium-java/src (same paths, so each solution replaces its exercise or lab) and runs Maven there.
// Usage: npm run verify-java  (accepts extra Maven arguments, for example -Plevel1)

import { cpSync, mkdtempSync, readdirSync, statSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join, resolve } from 'node:path';
import { spawnSync } from 'node:child_process';

const root = resolve(import.meta.dirname, '..');
const target = mkdtempSync(join(tmpdir(), 'academy-java-solutions-'));
const java = join(target, 'selenium-java');

cpSync(join(root, 'app'), join(target, 'app'), { recursive: true });
cpSync(join(root, 'selenium-java'), java, {
  recursive: true,
  filter: (src) => !src.includes(`${join('selenium-java', 'target')}`),
});

let replaced = 0;
function overlay(from, to) {
  for (const name of readdirSync(from)) {
    const source = join(from, name);
    if (statSync(source).isDirectory()) overlay(source, join(to, name));
    else {
      cpSync(source, join(to, name));
      replaced++;
    }
  }
}
overlay(join(java, 'solutions', 'src'), join(java, 'src'));
console.log(`Solutions applied: ${replaced}`);

const result = spawnSync('mvn', ['-B', '--no-transfer-progress', 'test', ...process.argv.slice(2)], {
  cwd: java,
  stdio: 'inherit',
  env: { ...process.env, PORT: process.env.PORT ?? '3200' },
});
console.log(`\nTemporary copy used: ${target}`);
process.exit(result.status ?? 1);
