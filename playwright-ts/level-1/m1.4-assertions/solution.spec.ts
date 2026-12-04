import { test, expect, type Page } from '@playwright/test';
import { logIn } from '../support';

async function add(page: Page, name: string) {
  await page
    .getByRole('article')
    .filter({ has: page.getByRole('heading', { name }) })
    .getByRole('button') // no name: after the first click the button says "Added"
    .click();
}

async function fillCart(page: Page) {
  await add(page, 'Thermal mug');
  await add(page, 'Thermal mug');
  await add(page, 'Notebook');
  await page.getByRole('link', { name: /Cart/ }).click();
}

test.beforeEach(async ({ page }) => {
  await logIn(page);
});

test('the cart counter goes up when adding', async ({ page }) => {
  await add(page, 'Travel backpack');
  await add(page, 'Notebook');
  await expect(page.getByTestId('cart-count')).toHaveText('2');
});

test('the cart shows one row per product', async ({ page }) => {
  await fillCart(page);
  await expect(page.getByRole('table').locator('tbody tr')).toHaveCount(2);
});

test('the cart total is correct', async ({ page }) => {
  await fillCart(page);
  await expect(page.getByTestId('total')).toHaveText('$597 MXN');
});

test('removing a product updates the cart', async ({ page }) => {
  await add(page, 'Travel backpack');
  await page.getByRole('link', { name: /Cart/ }).click();
  await page.getByRole('button', { name: 'Remove' }).click();
  await expect(page.getByText('Your cart is empty')).toBeVisible();
  await expect(page.getByRole('link', { name: 'Checkout' })).toBeHidden();
});

test('soft assertions: check several things even if one fails', async ({ page }) => {
  await expect.soft(page).toHaveTitle('QA Store | Products');
  await expect.soft(page.getByTestId('cart-count')).toHaveText('0');
  await expect.soft(page.getByRole('article')).toHaveCount(6);
});

test('fix a test that tests nothing', async ({ page }) => {
  await add(page, 'Travel backpack');
  await expect(page.getByTestId('cart-count')).toHaveText('1');
});
