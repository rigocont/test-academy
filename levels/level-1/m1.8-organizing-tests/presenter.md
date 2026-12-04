# Presenter notes: M1.8 Organizing tests

## Before the class

- Open the M1.8 `lab.spec.ts` (the messy file) to show the "before".
- Have the HTML report of a suite with nested `describe`s ready to show what the names look like.

## Session script

1. **`test.describe` (20 min).** Group the checkout tests and show the full name in the report (`Checkout › form validations › empty first name shows an error`).
2. **Hooks (25 min).** `beforeEach` runs before each test and keeps them independent. `beforeAll` runs once for the whole group: if it keeps state (a page, a user), the tests start depending on each other. Show the problem with an example.
3. **Helper functions (20 min).** Extract `logIn(page)` and `addProduct(page, name)`. The test reads in business language.
4. **Academy conventions (25 min).** Go through the list and review a real PR together with those criteria.

## Common mistakes

- Using `beforeAll` to log in and sharing the page between tests.
- Helper functions with hidden `expect`s that fail with confusing messages.
- Handing in `test.only` so that only one test runs in CI.

## Reference answers

1. `beforeEach` runs before each test; `beforeAll` runs only once before all the tests in the group.
2. If the previous one fails or the order changes, the next one fails even though its feature works, and it cannot run alone or in parallel.

## Wrap-up

Mention that in Level 2 these helper functions become Page Objects and fixtures.
