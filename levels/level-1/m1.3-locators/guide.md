# M1.3 Locators (14 h)

## Objective

Find elements robustly and know how to read CSS and XPath when there is no other option.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | What a locator is and why Playwright prefers "what the user sees" |
| 30 min | `getByRole`, `getByLabel`, `getByText`, `getByTestId` |
| 20 min | Chaining and filtering: `filter({ has })`, `filter({ hasText })` |
| 20 min | CSS and XPath: reading them, and why they are fragile |

## Key concepts

**Order of preference:**

| # | Locator | When | Example in the store |
|---|---|---|---|
| 1 | `getByRole` | Buttons, links, headings, tables, fields | `getByRole('button', { name: 'Log in' })` |
| 2 | `getByLabel` | Form fields with a label | `getByLabel('Zip code')` |
| 3 | `getByText` | Non-interactive text | `getByText('Your cart is empty')` |
| 4 | `getByTestId` | When there is no stable text or role | `getByTestId('cart-count')` |
| 5 | CSS | Last resort | `locator('[data-testid="total"]')` |
| 6 | XPath | Last resort | `locator('xpath=//article[h2="Thermal mug"]')` |

```ts
// Search INSIDE another element: the button of a specific product
const mug = page.getByRole('article').filter({ has: page.getByRole('heading', { name: 'Thermal mug' }) });
await mug.getByRole('button', { name: 'Add to cart' }).click();
```

**Why avoid fragile locators:** `ul > li:nth-child(4) > article > button` breaks if
the order of the products or the HTML changes. `getByRole` with a name keeps working
as long as the user sees the same thing.

**Tools:** UI mode (`--ui`) and the Inspector have a button to pick an element
on the page and see the locator Playwright recommends.

## Lab (4 h + 6 h of practice)

Solve the 6 pending tests in `lab.spec.ts`.

**Selenium + Java track:** solve the 6 pending tests in `academy/level1/m1_3_locators/LocatorsLabTest.java`.

## Selenium + Java track

Selenium has no `getByRole`. The order of preference becomes:

| # | Locator | Example in the store |
|---|---|---|
| 1 | `By.id` / `By.name` | `By.id("search")`, `By.name("username")` |
| 2 | `data-testid` with CSS | `By.cssSelector("[data-testid=cart-count]")` |
| 3 | Other CSS | `By.cssSelector("#checkout button[type=submit]")` |
| 4 | `By.linkText` | `By.linkText("Reports")` |
| 5 | XPath | `By.xpath("//article[h2='Thermal mug']")` |

XPath is the only way to find an element **by its visible text**, so it is the right tool when the
text is what identifies the element, such as a product by its name. `Store.product("Thermal mug")` does exactly that.
For a `<select>`, use `new Select(element).selectByVisibleText("Electronics")`.

## Review questions (Automation A question from the exam)

1. How do you find an element on a page (ID, XPath, CSS selector)? Which one do you prefer and why?
2. What do you do if two buttons say the same thing?
3. When would you ask the development team for a `data-testid`?

## For the instructor

- Do a live exercise: change the order of the products in `app/server.mjs` and show which locators break.
