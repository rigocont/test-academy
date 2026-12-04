# Presenter notes: M1.1 First Playwright project

## Before the class

- Have an empty folder to run `npm init playwright@latest` live (it takes 1 or 2 minutes to download browsers: start it at the beginning).
- Open this repo's `playwright.config.ts` for the tour.
- If the network is corporate, check beforehand that `npx playwright install` works with the proxy.

## Session script

1. **What Playwright is (15 min).** Three ideas: it waits by itself for the page to be ready (auto-waiting), it runs on Chromium, Firefox and WebKit, and it tests UI and API with the same tool.
2. **Demo of `npm init playwright@latest` (30 min).** Answer the questions out loud (TypeScript, `tests` folder, GitHub Actions: not for now). Run the example tests in the 3 browsers.
3. **Configuration tour (25 min).** In this repo's `playwright.config.ts` point out `baseURL`, `projects`, `webServer`, `trace` and `screenshot`. Ask what would happen if you removed `webServer` and the store was not running.
4. **Ways to run (20 min).** Terminal, `--headed` and `--ui`. Spend most of the time on `--ui`: picking a test, seeing each step and the timeline.

## Common mistakes

- Running `npm init playwright` inside this repo and overwriting its configuration. It must be in a separate folder.
- Port 3000 taken by another app: the `webServer` does not start.
- Firefox or WebKit not installed: `npx playwright install` with no arguments downloads all of them.

## Reference answers

1. To write relative paths (`page.goto('/')`) and switch environments by changing a single value.
2. Headless runs without a window (faster, it is what CI uses); `--headed` shows the browser so you can see what happens.
3. It starts the application before the tests and waits until it responds at the given URL.

## Wrap-up

The lab has a single `TODO`. What matters is that they run in the 3 browsers and read the two finished tests.
