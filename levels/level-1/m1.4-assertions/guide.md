# M1.4 Assertions (10 h)

## Objective

Write assertions that really check, that wait by themselves and that give useful error messages.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | What makes a good assertion |
| 30 min | Web-first assertions vs generic assertions |
| 20 min | Soft assertions and custom messages |
| 20 min | Demo: a test that "passes without testing anything" |

## Key concepts

**Web-first assertions** (on a locator or the page). They retry until they are met
or time runs out (5 s by default). They always take `await`.

```ts
await expect(page).toHaveURL(/products/);
await expect(page).toHaveTitle('QA Store | Cart');
await expect(page.getByTestId('total')).toHaveText('$597 MXN');
await expect(page.getByRole('article')).toHaveCount(6);
await expect(page.getByText('Your cart is empty')).toBeVisible();
await expect(page.getByRole('link', { name: 'Checkout' })).toBeHidden();
```

**Generic assertions** (on a value you already have). They do not retry.

```ts
expect(products).toHaveLength(6);
expect(user.role).toBe('qa');
expect(list).toContain('Thermal mug');
```

**The most common mistake:**

```ts
// WRONG: reads the text only once, at that instant. If the page has not updated yet, it fails.
expect(await page.getByTestId('cart-count').textContent()).toBe('1');

// RIGHT: waits until the counter says "1"
await expect(page.getByTestId('cart-count')).toHaveText('1');
```

**Soft assertions:** `expect.soft(...)` does not stop the test; it reports every failure at the end.
Useful for checking several pieces of data on one screen.

**Custom message:** `await expect(locator, 'the total must include 2 mugs').toHaveText(...)`.

## Lab (4 h + practice)

Solve the 6 pending tests in `lab.spec.ts`. The last one is a test that always passes: find out why.

**Selenium + Java track:** solve the 6 pending tests in `academy/level1/m1_4_assertions/AssertionsLabTest.java`.

## Selenium + Java track

Selenium does not retry assertions. The pattern is **wait, then assert**:

```java
wait.until(ExpectedConditions.textToBe(By.cssSelector("[data-testid=total]"), "$597 MXN"));
assertEquals("$597 MXN", driver.findElement(By.cssSelector("[data-testid=total]")).getText());

// The equivalent of expect.soft: run every check and report all the failures together
assertAll(
    () -> assertEquals("QA Store | Products", driver.getTitle()),
    () -> assertEquals(6, driver.findElements(By.tagName("article")).size()));
```

`assertNotNull(driver.findElement(...))` checks nothing: `findElement` never returns `null`.

## Review questions

1. Why is `toHaveText` better than comparing `textContent()`?
2. When would you use `expect.soft`?
3. How do you notice that a test is not checking anything?

## For the instructor

- Useful technique: ask them to change the expected value on purpose to check that the test fails. A test that has never failed has not been proven.
