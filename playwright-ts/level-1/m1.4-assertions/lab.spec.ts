import { test, expect, type Page } from '@playwright/test';
import { logIn, unsolved } from '../support';

// M1.4 Assertions
// Use web-first assertions: await expect(locator).toHaveText(...), toBeVisible(), toHaveCount()...
// They wait by themselves until they are met (or time runs out). Do not use expect(await locator.textContent()).
//   npx playwright test m1.4

async function add(page: Page, name: string) {
  await page
    .getByRole('article')
    .filter({ has: page.getByRole('heading', { name }) })
    .getByRole('button') // no name: after the first click the button says "Added"
    .click();
}

test.beforeEach(async ({ page }) => {
  await logIn(page);
});

test('the cart counter goes up when adding', async ({ page }) => {
  unsolved('add 2 different products and check that the counter says "2"');
});

test('the cart shows one row per product', async ({ page }) => {
  unsolved('add Thermal mug twice and Notebook once, go to the cart and check that the table body has 2 rows');
});

test('the cart total is correct', async ({ page }) => {
  // Thermal mug $249 × 2 + Notebook $99 = $597
  unsolved('with the same products, check that the total says "$597 MXN"');
});

test('removing a product updates the cart', async ({ page }) => {
  unsolved('add 1 product, remove it in the cart and check "Your cart is empty" and that "Checkout" is not visible');
});

test('soft assertions: check several things even if one fails', async ({ page }) => {
  // expect.soft does not stop the test when it fails: it reports every difference at the end.
  unsolved('on the products page check with expect.soft the title, the counter at "0" and that there are 6 items');
});

test('fix a test that tests nothing', async ({ page }) => {
  await add(page, 'Travel backpack');
  // This test always passes: it is missing await and the assertion waits for nothing.
  // It also compares against the wrong thing. Fix it so it fails if the counter is not "1".
  expect(page.getByTestId('cart-count')).toBeTruthy();
  unsolved('delete this line when you fix the assertion above');
});
