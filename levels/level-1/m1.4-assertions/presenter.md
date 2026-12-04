# Presenter notes: M1.4 Assertions

## Before the class

- Prepare the test that "passes without testing anything": an `expect(locator)` without `await` or an assertion on something that is always true.
- Have the cart page with 2 products ready to show `toHaveText` on the total.

## Session script

1. **A good assertion (20 min).** It checks the result the user cares about, it is specific and it fails with a clear message. "The total says $597 MXN" is better than "there is a total element".
2. **Web-first vs generic (30 min).** Web-first assertions retry for up to 5 s and take `await`; generic ones evaluate a value you already have, once. Show the cart counter with `textContent()` (fails sometimes) and with `toHaveText` (always passes).
3. **Soft assertions and messages (20 min).** Check 4 pieces of data on checkout with `expect.soft` and break 2: the report shows both failures together. Add a custom message and look at it in the report.
4. **The test that passes without testing anything (20 min).** Run it: it passes. Change the expected value to something absurd: it still passes. Ask why. This is the key technique of the module: make your test fail once on purpose.

## Common mistakes

- `expect(await locator.textContent()).toBe(...)` instead of `await expect(locator).toHaveText(...)`.
- Forgetting `await` on a web-first assertion: the test ends before checking.
- Using `expect.soft` everywhere: cascading failures fill the report with noise.

## Reference answers

1. `toHaveText` retries until the text matches; `textContent()` reads only once, even if the page has not updated.
2. To check several independent pieces of data on the same screen and see every difference in one run.
3. By changing the expected value on purpose: if the test still passes, it is not checking anything.

## Wrap-up

The last test in the lab always passes: the challenge is to explain why in the PR.
