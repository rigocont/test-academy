# M0.8 Asynchrony (6 h)

## Objective

Understand what a promise is, when `await` is needed and why the browser forces you to wait.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Why the browser and APIs are asynchronous |
| 25 min | Promises, `async` and `await` |
| 20 min | Errors with `try/catch` |
| 25 min | Demo: the same Playwright test with and without `await` |

## Key concepts

```ts
// A promise is "a value that will arrive later"
const promise = fetch('/api/products');       // no response yet

async function load() {                       // async: this function uses await
  const response = await fetch('/api/products'); // await: wait here
  return response.json();
}

// Errors in asynchronous code
try {
  await fetchUser(99);
} catch (error) {
  console.log('Does not exist');
}
```

**The rule for Playwright:** almost everything `page` or `expect(locator)` does returns
a promise. If you forget `await`, the test moves on without waiting and fails in strange ways
or, worse, passes without having checked anything.

```ts
// WRONG: does not wait for the click or the assertion
page.getByRole('button', { name: 'Log in' }).click();
expect(page.getByText('Products')).toBeVisible();

// RIGHT
await page.getByRole('button', { name: 'Log in' }).click();
await expect(page.getByText('Products')).toBeVisible();
```

## Lab (4 h)

1. Fix `greetUser` (it is missing an `await`).
2. Complete the other 3 functions.
3. Run `npx playwright test m0.8`.

`waitUntil` is a simple version of what Playwright does for you with auto-waiting.

## Review questions (Automation A question from the exam)

1. What happens if you forget `await` before a Playwright action?
2. Why is waiting a fixed time, like 3 seconds, a bad idea?

## For the instructor

- TypeScript does not always flag a missing `await`, which is why the first exercise is to find it by hand. Ask them to explain why the test was receiving `undefined`.
