# Presenter notes: M2.1 Applied OOP for tests

## Before the class

- Open `framework/pages/BasePage.ts` and `framework/components/Header.ts`.
- Prepare an example of a suite with no design: 3 tests with the same login and the same copied locators.

## Session script

1. **Why design (15 min).** Show the 3 duplicated tests and change the text of the "Log in" button: you have to touch 3 places. Multiply that by 200 tests.
2. **Inheritance and abstract classes (25 min).** Go through `BasePage`: `abstract path` forces each page to define it and `open()` is inherited. Try `new BasePage(page)` and read the error.
3. **Overriding (20 min).** Build `ReportWithSlow`, which overrides `format` and calls `super.format()`. Remove the `super` and show that the parent's behavior is lost.
4. **Composition vs inheritance (30 min).** "Is a" vs "has a". `BasePage` *has a* `Header`; pages do not inherit from it. Ask: should `CartPage` inherit from `ProductsPage` because both show products? (No: it *is not* a products page.)

## Common mistakes

- Deep hierarchies (`PageWithTable` → `PageWithTableAndFilters` → ...) that nobody understands.
- Forgetting `override`, so TypeScript does not warn you when the parent method is renamed.
- Exposing internal arrays without a copy: the test modifies them by accident.

## Reference answers

1. Because it defines the common skeleton and forces each report type to implement its own `format`; a "generic" report makes no sense.
2. The parent's whole behavior is replaced: only what you wrote in the child remains.
3. So the caller cannot modify the class's internal state.
4. A subclass redefines an inherited method with the same signature to change or extend its behavior; it can reuse the original with `super`.

## Wrap-up

Extra task: in `BasePage` and `Header`, mark where there is inheritance and where there is composition. They will use it in M2.2.
