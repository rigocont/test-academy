// M3.11 Prepares a practice repository with a realistic history.
// Usage:  node levels/level-3/m3.11-advanced-git/prepare-practice.mjs
// It creates the folder in the system's temporary directory and prints the path. It does not touch this repo.

import { mkdtempSync, writeFileSync, appendFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { execFileSync } from 'node:child_process';

const dir = mkdtempSync(join(tmpdir(), 'git-practice-'));
const git = (...args) => execFileSync('git', args, { cwd: dir, stdio: 'pipe' }).toString().trim();
const write = (file, text) => writeFileSync(join(dir, file), text);
const append = (file, text) => appendFileSync(join(dir, file), text);
const commit = (message) => {
  git('add', '-A');
  git('commit', '-q', '-m', message);
};

git('init', '-q', '-b', 'main');
git('config', 'user.name', 'QA Learner');
git('config', 'user.email', 'learner@example.com');

write('login.spec.ts', "test('valid login', async () => {});\n");
commit('Add login test');
write('cart.spec.ts', "test('add product', async () => {});\n");
commit('Add cart test');
git('tag', 'v1.0');

// Release branch with a hotfix.
git('switch', '-q', '-c', 'release/1.0');
append('login.spec.ts', "test('locked user', async () => {});\n");
commit('Hotfix: locked user test');

// Feature branch with messy commits for squash / interactive rebase.
git('switch', '-q', 'main');
git('switch', '-q', '-c', 'feature/checkout');
write('checkout.spec.ts', "test('checkout', async () => {});\n");
commit('wip');
append('checkout.spec.ts', "test('checkout without zip code', async () => {});\n");
commit('wip 2');
append('checkout.spec.ts', '// TODO remove console.log\n');
commit('fix typo');

// main moves forward in the meantime, including a commit that breaks the suite.
git('switch', '-q', 'main');
append('cart.spec.ts', "test('empty cart', async () => {});\n");
commit('Add empty cart test');
write('playwright.config.ts', 'export default { retries: 5, timeout: 1000 };\n');
commit('Change configuration (breaks the suite in CI)');

console.log(`Practice repository ready at:\n  ${dir}\n`);
console.log(git('log', '--oneline', '--graph', '--all', '--decorate'));
