# Presenter notes: M0.1 Work environment

## Before the class

- Send the download links for Node.js LTS, Git and VS Code 2 days ahead, and ask learners to install them if they can.
- Have the repo cloned and the store running (`npm run app`) to show it at the start.
- Prepare a clean machine or a new account to install live.

## Session script

1. **What we will build (15 min).** Open the practice store and run `npm run verify-solutions -- --project=level-1 --headed` so they see the browser moving by itself. Explain the 5-level path and that everything is handed in as a pull request.
2. **Guided installation (30 min).** Install Node.js, Git and VS Code live. After each one, everyone runs `node --version`, `git --version` and opens VS Code. Do not move on until most people have all three.
3. **The terminal (30 min).** Practice `pwd`, `ls`, `cd` and `cd ..` together until you reach `levels/level-0`. Ask someone to share their screen and navigate while the others dictate.
4. **Clone and run (15 min).** `git clone`, `npm install`, `npx playwright install chromium`, `npm run test:level0`. Make clear that it is normal to see almost everything in red.

## Common mistakes

- Old Node.js (16 or 18): `npm install` fails or Playwright does not start. Fix: install the current LTS.
- On Windows, commands that fail because of paths with spaces. Use the VS Code integrated terminal.
- Running `npm install` outside the repo folder: it cannot find `package.json`.
- A corporate proxy blocking the Chromium download: have your network's `HTTPS_PROXY` variable at hand.

## Reference answers

1. `npm` installs packages and runs scripts from `package.json`; `npx` runs a project tool without installing it globally.
2. TypeScript flags errors (types, misspelled names) before you run the test, and the editor autocompletes.
3. It reads the dependencies in `package.json` and downloads them into `node_modules`.

## Wrap-up

Remind them of the "done" criteria: tests that run (even if they fail), the store open and `hello.ts` working. Anyone who did not finish the installation books 15 minutes with you before M0.2.
