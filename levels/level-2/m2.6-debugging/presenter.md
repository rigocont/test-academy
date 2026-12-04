# Presenter notes: M2.6 Exceptions and debugging

## Before the class

- Run `npx playwright test m2.6` to have the 5 traces of the broken tests.
- Study the 5 failures with `solution.spec.ts` so you know the cause of each one; do not reveal it in class.

## Session script

1. **Reading an error (20 min).** Take a real error and read it from top to bottom: which action, which locator, how long it waited, the *call log* and the line of code.
2. **Trace Viewer (30 min).** Open a trace: actions, before and after snapshots, network and console. Show how to find the exact moment when the page was not the way the test expected.
3. **Custom errors (20 min).** `throw new Error('The table has no "Status" column')` vs an `undefined` with no context. Message on the assertion: `expect(status, body).toBe(201)` shows the error body when it fails.
4. **Classifying failures (20 min).** Using the table in the guide, classify the lab's first broken test together. The other 4 are for the lab.

## Common mistakes

- Fixing without understanding: changing the locator until it passes.
- Catching errors with `try/catch` and carrying on: the test passes while hiding the problem.
- Classifying everything as "flaky".

## Reference answers

1. The state of the page before and after each action, the network requests, the console and the time of each step.
2. Because an unhandled dialog would block the page; Playwright closes (cancels) it so the test does not hang.
3. By checking the API response in the trace: if the API responds wrongly, it is backend; if it responds correctly and the screen shows something else, it is frontend; if it fails only in one environment or with network errors, it is environment.

## Wrap-up

In the PR, for each test: what the error says, what the trace showed, the cause and the classification. Then the fix.
