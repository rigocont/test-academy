# M3.6 Mocking and virtualization (12 h)

## Objective

Test how the interface reacts to errors, latency and odd data that are hard to cause
on a real backend, and know when a mock gives a false sense of safety.

## Live session (1.5 h, testing a UI without a backend)

| Time | Topic |
|---|---|
| 20 min | `page.route()`: intercept, `fulfill`, `continue`, `abort`, `fetch` |
| 25 min | Live: the products page with a 500, with no network and with 3 s of latency |
| 15 min | HAR: record real responses and replay them (`routeFromHAR`) |
| 30 min | When to mock and when not to |

## Key concepts

```ts
await page.route('**/api/products', (route) => route.fulfill({ status: 500 }));      // error
await page.route('**/api/products', (route) => route.fulfill({ json: [/* ... */] })); // tailored data
await page.route('**/api/products', (route) => route.abort('failed'));               // no network
await page.route('**/api/products', async (route) => {                                 // change the real one
  const response = await route.fetch();
  const json = await response.json();
  json[0].price = 1;
  await route.fulfill({ response, json });
});
```

- The route is registered **before** `goto`. If the page already asked for the data, the mock arrives too late.
- `page.route` only affects that page; `context.route` affects every page in the context. `request` (APIRequestContext) does **not** go through `route`.
- **HAR:** `await page.routeFromHAR('data/products.har', { update: true })` records the first time; after that it replays.

| Mock when... | Do not mock when... |
|---|---|
| You want to test an error you cannot cause (500, timeout) | You want to know whether the integration works |
| A third-party service charges money or is unstable | The backend contract changes often (the mock goes stale) |
| You need extreme data (empty list, 10,000 items) | It is the only test for that flow |

Course rule: for every flow with mocks, at least one end-to-end test without mocks.

## Lab (3 h + 6 h of practice)

Solve `lab.spec.ts`. Run `npx playwright test m3.6`.

**Challenge:** record a HAR of `/api/products` and write a test that runs without the server
(turn it off and use `routeFromHAR` without `update`).

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level3/m3_6_mocking/`.
Run it with `mvn test -Dtest='academy/level3/m3_6_mocking/**'` from `selenium-java/`.

Selenium cannot change the browser's requests by itself, so the lab puts a **WireMock** server between the browser and the store. By default WireMock forwards everything to the store (`proxiedFrom`). Each test adds a stub for `GET /api/products` that wins over it: a 500, invented data, `withFixedDelay(1500)` or `withFault(...)`. Solve `MockingLabTest.java`. Selenium 4 can also intercept requests through Chrome DevTools, but that depends on the exact Chrome version.

## Review questions

1. Why does a mock of `/api/products` not affect `request.get('/api/products')`?
2. What is the risk of a suite where 100 % of the tests use mocks?
3. What is the difference between `route.continue()` and `route.fetch()`?
