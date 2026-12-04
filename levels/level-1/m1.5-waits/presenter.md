# Presenter notes: M1.5 Waits

## Before the class

- Prepare the sales report test with `waitForTimeout(1500)`. The report takes between 1 and 3 s at random, so it will fail some of the time.
- Have the terminal ready with `npx playwright test m1.5 --repeat-each=10`.

## Session script

1. **Why they fail "sometimes" (20 min).** The test is faster than the app: it looks for something that does not exist yet. Ask who has had a test that passes on their machine and fails in CI.
2. **Auto-waiting (25 min).** Before a `click` Playwright checks that the element exists, is visible, is stable, is enabled and receives events. Log in with the `slow` user (1.5 s) without adding any wait and show that it works.
3. **Report demo (25 min).** Run the `waitForTimeout` version with `--repeat-each=10` and count the failures. Replace it with `await expect(page.getByRole('status')).toHaveText('Report ready')` and run again: 10 out of 10, and faster.
4. **Navigation and network (20 min).** `toHaveURL` for navigation. `waitForResponse` set up before the action. Show what happens if you put it after: the response has already arrived and the wait never ends.

## Common mistakes

- Increasing the `waitForTimeout` instead of waiting for a condition.
- Increasing the global timeout in the configuration so it passes.
- Putting `await page.waitForResponse(...)` after the action that triggers the request.

## Reference answers

1. With a web-first assertion on the condition that matters (`toBeVisible`, `toHaveText`), or by relying on the action's auto-waiting.
2. If the app takes longer than the wait, it fails; if it takes less, you waste that time on every run.
3. Because the response may arrive before you start listening and the wait is never fulfilled.

## Wrap-up

Acceptance criterion for the lab: the report test passes with `--repeat-each=10`. Ask for a screenshot of that run in the PR.
