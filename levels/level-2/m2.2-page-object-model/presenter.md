# Presenter notes: M2.2 Page Object Model

## Before the class

- Have the empty (stub) `framework/pages/LoginPage.ts` open and its `.solution.ts` as a reference, without showing it.
- Open `m2.2-page-object-model/lab.spec.ts`: the tests are already written and use the Page Objects.

## Session script

1. **The problem (15 min).** Use the editor to search how many times `getByRole('button', { name: 'Log in' })` appears in the Level 1 labs. If the button changes, all of them break.
2. **Build `LoginPage` live (30 min).** Locators as `get`, the method `logIn(username, password)` and `logInAs(username)`, which checks that it reached products. Use the class in a test and run it.
3. **What goes where (25 min).** Using the table in the guide: locators and actions in the Page Object; case assertions and data in the test. Show a Page Object with `expect(total).toHaveText('$597')` inside and explain why it is a bad idea: that value belongs to the case, not to the page.
4. **Reusable components (20 min).** The `Header` appears on every page: it is a component that pages *have*. Go through its code.

## Common mistakes

- Methods that `expect` the result of the case.
- Locators stored as properties in the constructor instead of `get` (it works in Playwright, but it hides when they are evaluated).
- Methods with technical names (`clickButton2`) instead of user actions (`checkout`).
- Modifying `lab.spec.ts` so it passes: the exercise is to complete the framework.

## Reference answers

1. A pattern that represents each page as a class with its locators and actions, so tests speak in business language and UI changes are fixed in one place.
2. Because the expected result belongs to the case; the same action can have different results depending on the data.
3. One: the login Page Object.

## Wrap-up

The 4 Page Objects marked with ✏️ M2.2 in the level README. `lab.spec.ts` is not touched.
