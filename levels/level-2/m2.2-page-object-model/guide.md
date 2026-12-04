# M2.2 Page Object Model (18 h)

## Objective

Separate the "how" (locators and steps) from the "what" (what the test checks) with Page Objects.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 15 min | The problem: one button changes and 40 tests break |
| 30 min | Demo: build `LoginPage` live |
| 25 min | What goes in the Page Object and what goes in the test |
| 20 min | Reusable components: the `Header` |

## Key concepts

| In the Page Object | In the test |
|---|---|
| Locators | Assertions (`expect`) |
| Page actions (`logIn`, `add`) | The case's data |
| Waits that belong to the page (`waitForLoad`) | The order of the case's steps |

```ts
// Page Object: exposes locators and actions, with no test case assertions
export class CartPage extends BasePage {
  readonly path = '/cart.html';
  get total(): Locator { return this.page.getByTestId('total'); }
  async remove(name: string) {
    await this.row(name).getByRole('button', { name: 'Remove' }).click();
  }
}

// Test: reads like the test case
await cart.remove('Thermal mug');
await expect(cart.total).toHaveText('$99 MXN');
```

**The framework's design decisions:**

- Locators are exposed as `get` so they are evaluated when they are used.
- Methods that receive a name (`card(name)`, `row(name)`) return a `Locator`, they do not click. That way the test decides what to do with it.
- `logInAs()` does check that it reached products: it is a precondition of the page, not of the case.

## Lab (4 h + 12 h of practice)

1. Read `framework/components/Header.ts` and `framework/pages/BasePage.ts`.
2. Complete the 4 Page Objects marked with ✏️ M2.2 in the [level README](../README.md).
3. Run `npx playwright test m2.2` until the 6 tests pass. Do not modify `lab.spec.ts`.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_2_page_object_model/`, code in `selenium-java/src/test/java/academy/framework/pages/`.
Run it with `mvn test -Dtest='academy/level2/m2_2_page_object_model/**'` from `selenium-java/`.

The tests in `PageObjectLabTest.java` are already written. Complete `LoginPage`, `ProductsPage`, `CartPage` and `CheckoutPage` until they pass. `Header` and `BasePage` are complete examples.

- Locators are methods that return `By`, not `WebElement`. The test waits on them: `wait.until(textToBe(cart.total(), "$597 MXN"))`. A `WebElement` found too early goes stale when the page redraws.
- Actions wait for what they need, for example `add()` waits for the product card to be visible.
- Plain Page Objects are recommended. `PageFactory` with `@FindBy` also exists, but it hides when the element is looked up.

## Review questions (Automation B question from the exam)

1. What is the Page Object Model?
2. Why does the Page Object not `expect` the result of the case?
3. If the text of the "Log in" button changes, how many files do you have to touch?
