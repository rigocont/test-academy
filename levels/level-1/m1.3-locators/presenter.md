# Presenter notes: M1.3 Locators

## Before the class

- Run `npx playwright test m1.3 --ui` and have the element picker button (*pick locator*) ready.
- Make a copy of `app/server.mjs` for the demo where you change the order of the products, and revert it when you finish.

## Session script

1. **What a locator is (20 min).** A locator is a way to find something, not the element itself: it is looked up again every time it is used. Playwright prefers what the user sees (role and text) because it changes less than the HTML.
2. **`getByRole`, `getByLabel`, `getByText`, `getByTestId` (30 min).** Go through the table in the guide using the store. Use *pick locator* in UI mode so they see what Playwright suggests.
3. **Chaining and filtering (20 min).** The Thermal mug's "Add to cart" button: first the article with that heading, then the button inside it. Ask what happens if they use only `getByRole('button', { name: 'Add to cart' })` (strict mode violation: there are 6).
4. **CSS and XPath (20 min).** Write `ul > li:nth-child(4) > article > button`, change the order of the products in `app/server.mjs` and show how it breaks while `getByRole` with a filter keeps working.

## Common mistakes

- Copying the CSS selector DevTools gives you ("Copy selector"): it is usually long and fragile.
- Using `nth()` or `first()` to "solve" a strict mode violation instead of making the locator specific.
- Searching for partial text that appears in several places.

## Reference answers

1. By role and accessible name first (`getByRole`), then label, text and test id. CSS and XPath only as a last resort because they depend on the structure of the HTML.
2. Find the container that tells them apart (a product's article, a table row) and look for the button inside it with `filter`.
3. When the element has no stable text or role (icons, counters, changing values), or the text changes with the language.

## Wrap-up

Revert `app/server.mjs`. The lab is 6 tests; ask them to justify one locator they chose in the PR.
