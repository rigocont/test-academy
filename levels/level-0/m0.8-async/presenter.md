# Presenter notes: M0.8 Asynchrony

## Before the class

- Prepare two versions of the same login test: with `await` and without `await`.
- Open `greetUser` from the exercise, which has the missing `await`.

## Session script

1. **Why it is asynchronous (20 min).** Analogy: ordering food at a restaurant. You do not stand in the kitchen; they give you a ticket (the promise) and you carry on. Open DevTools and show that `/api/products` takes 600 ms.
2. **Promises, `async` and `await` (25 min).** Write `load()` with `fetch`. Print the promise without `await` (`Promise { <pending> }`) and then with `await`.
3. **`try/catch` (20 min).** Fetch a user that does not exist and catch the error. Explain that tests almost never catch errors: you let the test fail.
4. **Demo with and without `await` (25 min).** Run the test without `await`: it passes without checking anything or fails with a strange error. Add the `await`s and run again. This demo is the most important one in the level.

## Common mistakes

- Forgetting `await` before `expect(locator)`: the test passes without checking.
- Using `await` inside a function that is not `async`.
- Trying to "fix" waits with a fixed time.

## Reference answers

1. The test moves on without waiting: the action may not have happened when the assertion runs, or the assertion is never evaluated.
2. If the app takes longer, it fails; if it takes less, you waste time. You have to wait for a condition, not a time.

## Wrap-up

`waitUntil` is a simple version of Playwright's auto-waiting. Ask them to explain in their PR why `greetUser` was receiving `undefined`.
