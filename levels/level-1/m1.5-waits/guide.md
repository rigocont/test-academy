# M1.5 Waits (10 h)

## Objective

Understand Playwright's auto-waiting, remove fixed waits and fix unstable (flaky) tests.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Why UI tests fail "sometimes" |
| 25 min | Auto-waiting: what Playwright checks before each action |
| 25 min | Demo: the report test with `waitForTimeout`, run it 10 times and fix it |
| 20 min | Waiting for navigation and network responses |

## Key concepts

Before a `click()`, Playwright waits for the element to exist, be visible, be stable,
be enabled and receive events. Web-first assertions retry until they are met.
That is why you almost never need to wait by hand.

```ts
// WRONG: fixed wait. If the server takes longer, it fails. If it takes less, you waste time.
await page.waitForTimeout(3000);

// RIGHT: wait for what you care about to happen
await expect(page.getByRole('status')).toHaveText('Report ready');
await expect(page.getByText('Loading products...')).toBeHidden();
await expect(page).toHaveURL(/products/);

// Wait for a network response: set it up BEFORE the action that triggers it
const response = page.waitForResponse('**/api/products');
await page.reload();
expect((await response).status()).toBe(200);
```

**Finding unstable tests:**

```bash
npx playwright test m1.5 --repeat-each=10
```

The store has three slow spots on purpose: the products API (600 ms), the
`slow` user (1.5 s to log in) and the sales report (between 1 and 3 s, at random).

## Lab (4 h + practice)

Solve the 4 tests in `lab.spec.ts`. The report test must pass with `--repeat-each=10`.

**Selenium + Java track:** solve the 4 tests in `academy/level1/m1_5_waits/WaitsLabTest.java`.
The report test must pass 10 times in a row.

## Selenium + Java track

Selenium does **not** auto-wait. You have three options, and only one is recommended:

| Wait | Verdict |
|---|---|
| `Thread.sleep(1500)` | Never. Slow when the page is fast, flaky when it is slow |
| Implicit wait (`driver.manage().timeouts().implicitlyWait(...)`) | Avoid. Applies to every `findElement` and mixes badly with explicit waits |
| Explicit wait (`WebDriverWait`) | Yes. Waits for a specific condition, up to a limit |

```java
wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loading")));
wait.until(ExpectedConditions.textToBe(By.id("status"), "Report ready"));
wait.until(d -> d.findElements(By.tagName("article")).size() == 6);   // your own condition
```

## Review questions (Automation A question from the exam)

1. How do you wait for an element to load before interacting with it?
2. Why does `waitForTimeout` make tests both slow and unstable?
3. Why is `waitForResponse` called before the action and not after?

## For the instructor

- Run the `waitForTimeout` version live with `--repeat-each=10` so they see the random failures.
