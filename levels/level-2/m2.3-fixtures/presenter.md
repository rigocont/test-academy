# Presenter notes: M2.3 Fixtures

## Before the class

- Open `framework/fixtures.ts` and the M2.2 and M2.3 `lab.spec.ts` side by side to compare.
- Have a `console.log` ready inside a fixture to show when it runs.

## Session script

1. **What a fixture is (20 min).** `page` and `request` already are fixtures: Playwright creates them only if the test asks for them and cleans them up at the end. Show a test that does not ask for `page` and does not open a browser.
2. **`test.extend` (30 min).** Create `loginPage` live: prepare, `use()`, clean up. Add `console.log` before and after `use()` to see the order in the terminal.
3. **Composition and options (20 min).** `productsPage` depends on `loginPage`. Then the `user` option with `test.use({ user: 'admin' })` in a `describe`.
4. **Fixtures vs `beforeEach` (20 min).** `beforeEach` always runs, even if the test does not need it; the fixture only when it is requested, and it can be reused across files.

## Common mistakes

- Forgetting `await use(...)`: the test never receives the value and hangs.
- Importing `test` from `@playwright/test` instead of `framework/fixtures` and not having the custom fixtures.
- Doing work in the fixture that only some tests need (creating heavy data for everyone).

## Reference answers

1. The fixture is created only when the test asks for it, is reused across files and brings its own cleanup; `beforeEach` runs for every test in the block.
2. It runs when the test ends, even if it failed: it is the place to clean up.
3. With `test.use({ user: 'other' })` in the file or in a `describe`.

## Wrap-up

Challenge: compare the lines in the M2.2 and M2.3 labs for the same tests.
