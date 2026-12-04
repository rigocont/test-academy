# Presenter notes: M1.7 Recording and debugging

## Before the class

- Have the store running in one terminal and another ready for `npx playwright codegen http://localhost:3000`.
- Record the full flow once before class and keep the result to compare it with the clean version.

## Session script

1. **Codegen demo (25 min).** Record login, adding 2 products, cart and checkout. Show how to add an assertion from the recorder toolbar.
2. **Cleaning up the code (25 min).** Using the table in the guide, clean up the recorded code live: remove unnecessary clicks, change long locators, add assertions and split into short tests. Count the lines before and after.
3. **`--debug` and the Inspector (25 min).** `npx playwright test m1.2 --debug`: step through, check the highlighted locator and edit it in the Inspector. Then put a `page.pause()` in the middle of a test.
4. **When yes and when no (15 min).** Yes: discovering locators and exploring a new screen. No: handing in tests without reviewing them.

## Common mistakes

- Handing in recorded code without assertions.
- Leaving `page.pause()` in the code you hand in: the suite hangs in CI.
- Recording with data that depends on the moment (a freshly created order) and does not exist on the next run.

## Reference answers

1. It has no assertions, it includes unnecessary steps, fragile locators and one huge test.
2. `--debug` opens the Inspector from the start of the test; `page.pause()` opens it at the exact point in the code where you put it.

## Wrap-up

In the next session compare two clean versions from different learners live: it is a good code review exercise.
