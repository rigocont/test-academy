import { test, expect } from '@playwright/test';
import { logIn, unsolved } from '../support';

// M1.3 Locators
// Order of preference: getByRole > getByLabel / getByText > getByTestId > CSS > XPath.
//   npx playwright test m1.3

test.beforeEach(async ({ page }) => {
  await logIn(page);
});

test('example: find a product by its name and add it', async ({ page }) => {
  // A product is an <article>. We filter the one that contains the heading "Thermal mug"
  // and look for its button inside it. That way we do not depend on the order of the list.
  const mug = page.getByRole('article').filter({ has: page.getByRole('heading', { name: 'Thermal mug' }) });
  await mug.getByRole('button', { name: 'Add to cart' }).click();
  await expect(page.getByTestId('cart-count')).toHaveText('1');
});

test('getByLabel: search for a product', async ({ page }) => {
  unsolved('type "keyboard" in "Search products" and check that only 1 item is left visible');
});

test('getByRole with a name: add the headphones', async ({ page }) => {
  unsolved('add "Wireless headphones" as in the example and check that its button says "Added"');
});

test('selectOption: filter by category', async ({ page }) => {
  unsolved('pick "Electronics" in "Category" and check that there are 2 items');
});

test('getByText: no results message', async ({ page }) => {
  unsolved('search for "bicycle" and check that "No matching products" is visible');
});

test('CSS and XPath: the same element in two ways', async ({ page }) => {
  // Sometimes there is no other option, which is why you need to be able to read them.
  unsolved('check the backpack price with a CSS locator and then with an XPath one. Both must contain "$899"');
});

test('rewrite a fragile locator', async ({ page }) => {
  // This locator depends on the order and structure of the HTML: it breaks if the design changes.
  // await page.locator('ul > li:nth-child(4) > article > button').click();
  unsolved('rewrite the line above with getByRole and filter to add the Thermal mug');
});
