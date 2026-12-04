# Level 1. Beginner

**For whom:** QA who already knows basic programming (Level 0 or equivalent) and wants to write their first automated tests.
**Goal:** write, run and understand UI and API tests with the track's tool (Playwright, or Selenium with REST Assured), with guidance.
**Tracks:** the topics name the Playwright tools; the Selenium + Java equivalents are in [Tool tracks](../02-tracks.md#module-equivalence-levels-01).
**Guided hours:** 90 h (~15 weeks at 6 h/week).
**Role at the end:** QA Jr in automation.

## Modules

| # | Module | Topics | Live | Lab | Hours |
|---|---|---|---|---|---|
| M1.1 | First automation project | `npm init playwright`, project structure, basic `playwright.config.ts`, browsers | Create a project from scratch | Run the example tests on the 3 browsers | 6 h |
| M1.2 | Anatomy of a test | `test()`, `page`, `goto`, actions (`click`, `fill`, `check`, `selectOption`), Arrange-Act-Assert structure | From a manual test case to a spec | Automate 3 test cases written in Level 0 | 10 h |
| M1.3 | Locators | `getByRole`, `getByText`, `getByLabel`, `getByTestId`, CSS, XPath, why to prefer user-facing locators, chaining and filtering | Compare fragile vs robust locators | Rewrite tests with fragile locators | 14 h |
| M1.4 | Assertions | `expect`, web-first assertions (`toBeVisible`, `toHaveText`, `toHaveURL`, `toHaveCount`), generic vs page assertions, soft assertions | What makes a good assertion | Add assertions to tests that "pass without testing anything" | 10 h |
| M1.5 | Waits | Auto-waiting, why not to use `waitForTimeout`, waiting for navigation, responses and states | Demo of a flaky test and its fix | Fix 5 flaky tests | 10 h |
| M1.6 | Running and reading results | CLI (`--headed`, `--project`, `-g`), UI mode, HTML report, screenshots and videos on failure | Reading a failure report | Diagnose failures from the report | 8 h |
| M1.7 | Recording and basic debugging | `npx playwright codegen`, Inspector, `--debug`, when codegen helps and when it does not | Record and then clean up a test | Turn recorded code into a readable test | 8 h |
| M1.8 | Organizing tests | `test.describe`, `beforeEach`/`afterEach`, clear names, one file per feature | Academy conventions | Reorganize a messy suite | 8 h |
| M1.9 | First API tests | `request` fixture, `get`/`post`, `toBeOK()`, checking status and JSON fields | From the Level 0 exploration to code | Automate the 5 endpoints documented in M0.9 | 12 h |
| M1.10 | Git in the testing workflow | `.gitignore` for Playwright, small commits, a branch per lab | What a good test PR looks like | The whole level is delivered by PR | 4 h |

## Final project

**"Smoke suite":** 10 UI tests and 5 API tests on the repo's practice store:
login, search, add to cart, checkout and API checks. Requirements: no
`waitForTimeout`, user-facing locators, passes 5 times in a row, HTML report attached to the PR.
Details in [levels/level-1](../../levels/level-1/README.md#final-project-smoke-suite).

## Exit criteria

The person can, with minimal guidance:

- Turn a manual test case into a readable Playwright test.
- Choose a robust locator and explain why.
- Explain auto-waiting and fix a test that is flaky because of waits.
- Read a failure report and say whether it is a bug in the app or in the test.
- Write an API test that checks status and content.
- Answer the Automation and API A questions at a "Competent" level.
