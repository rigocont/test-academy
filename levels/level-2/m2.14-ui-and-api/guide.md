# M2.14 UI + API together (14 h)

## Objective

Prepare data and the session through the API and check through the UI only what the user sees. Faster, more stable tests.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Why not do everything through the UI |
| 25 min | Signing in without the login screen: `addInitScript` and `storageState` |
| 25 min | Create data through the API and check it in the UI, and the other way around |
| 20 min | Data cleanup: create unique data vs delete it at the end |

## Key concepts

```ts
// Session through the API: the token goes into localStorage before the page loads
await page.addInitScript(([u, t]) => {
  localStorage.setItem('username', u);
  localStorage.setItem('token', t);
}, [username, token]);
await page.goto('/orders.html');
```

| Step | Through the API | Through the UI |
|---|---|---|
| Sign in | ✅ (except in the login tests) | |
| Create test data | ✅ | |
| The action under test | | ✅ |
| Check what the user sees | | ✅ |
| Check the real result | ✅ (the API is the source of truth) | |

Level 3 uses `storageState` to save the session once and reuse it across the whole suite.

## Lab (4 h + 10 h of practice)

Complete the `ordersPage` fixture in `framework/fixtures.ts`. Run `npx playwright test m2.14`
and compare the time with `npx playwright test m2.4`.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_14_ui_and_api/`, code in `selenium-java/src/test/java/academy/framework/Fixtures.java`.
Run it with `mvn test -Dtest='academy/level2/m2_14_ui_and_api/**'` from `selenium-java/`.

The tests in `UiAndApiLabTest.java` are already written. Complete `ordersPage` in `Fixtures.java`. Selenium has no `addInitScript`, and `localStorage` belongs to an origin. So open a light page of the store first (`/health`), set `username` and `token` with `JavascriptExecutor`, and then open the orders page.

## Review questions

1. Which tests should sign in through the UI?
2. Why does the "pay through the UI" test also check through the API?
