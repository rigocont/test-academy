# Presenter notes: M2.14 UI + API together

## Before the class

- Run `npx playwright test m2.4` and `npx playwright test m2.14` with the solutions and write down the time of each for the comparison.
- Open the `ordersPage` fixture (stub) in `framework/fixtures.ts`.

## Session script

1. **Why not everything through the UI (20 min).** A "pay order" test through the UI has to log in, create the order by filling in the checkout and search for it. The only thing under test is the "Mark as paid" button. Everything else can go through the API.
2. **Session without the login screen (25 min).** `addInitScript` puts the token in `localStorage` before the page loads. Show in DevTools > Application that the token is there. Preview Level 3's `storageState`.
3. **Create through the API, check in the UI, and the other way around (25 min).** Create an order through the API, open it in the UI and pay it with the button. Then check through the API that the status changed: the API is the source of truth.
4. **Data cleanup (20 min).** Creating unique data vs deleting it at the end. In this store we create unique data; in a real shared environment it is better to clean up in the fixture after `use()`.

## Common mistakes

- Logging in through the API in the tests of the login itself.
- Checking only the screen after an action and not the real result.
- Setting the token after `goto`: the page has already redirected to the login.

## Reference answers

1. The ones that test the login itself: valid credentials, invalid credentials, locked user, logging out.
2. Because the screen can show "paid" even if the server did not save it; the API confirms the real result.

## Wrap-up

Have them compare the time of M2.14 against M2.4 and put it in the PR.
