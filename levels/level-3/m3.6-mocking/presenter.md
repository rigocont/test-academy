# Presenter notes: M3.6 Mocking and virtualization

## Before the class

- Open `/products.html` with a session and DevTools on the Network tab.
- Prepare a recorded HAR of `/api/products` for the `routeFromHAR` demo.

## Session script

1. **`page.route()` (20 min).** Intercept `/api/products` and go through the four possible answers: `fulfill`, `continue`, `abort` and `fetch` + `fulfill`.
2. **The page with errors (25 min).** Live: a 500 response (the error message appears), no network with `abort` (same message), 3 seconds of latency ("Loading products..." visible) and a single fake product.
3. **HAR (15 min).** `routeFromHAR` with `update: true` records; without `update`, it replays. Turn off the server and run the test with the HAR.
4. **When to mock and when not to (30 min).** Discuss the table in the guide. Case: a suite with 100 % mocks is green while production is down because the contract changed. Course rule: for every flow with mocks, at least one end-to-end test without mocks.

## Common mistakes

- Registering the route after `goto`: the request already went out.
- Expecting `page.route` to affect `request.get`: the `APIRequestContext` does not go through the page's routes.
- Mocks nobody updates when the API changes.

## Reference answers

1. Because `request` is an HTTP client independent of the browser; routes only intercept what the page asks for.
2. Everything passes even if the real integration is broken: mocks test the UI's reaction, not that the backend works.
3. `continue()` lets the request go to the server (optionally modified); `fetch()` makes it for you and gives you the response so you can change it before delivering it with `fulfill`.

## Wrap-up

Challenge: record a HAR and run a test with the server turned off.
