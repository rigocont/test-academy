import { test, expect } from '@playwright/test';
import { logIn } from '../support';

test.beforeEach(async ({ page }) => {
  await logIn(page);
});

test('example: find a product by its name and add it', async ({ page }) => {
  const mug = page.getByRole('article').filter({ has: page.getByRole('heading', { name: 'Thermal mug' }) });
  await mug.getByRole('button', { name: 'Add to cart' }).click();
  await expect(page.getByTestId('cart-count')).toHaveText('1');
});

test('getByLabel: search for a product', async ({ page }) => {
  await page.getByLabel('Search products').fill('keyboard');
  await expect(page.getByRole('article')).toHaveCount(1);
  await expect(page.getByRole('heading', { name: 'Mechanical keyboard' })).toBeVisible();
});

test('getByRole with a name: add the headphones', async ({ page }) => {
  const headphones = page.getByRole('article').filter({ has: page.getByRole('heading', { name: 'Wireless headphones' }) });
  const button = headphones.getByRole('button');
  await button.click();
  await expect(button).toHaveText('Added');
});

test('selectOption: filter by category', async ({ page }) => {
  await page.getByLabel('Category').selectOption({ label: 'Electronics' });
  await expect(page.getByRole('article')).toHaveCount(2);
});

test('getByText: no results message', async ({ page }) => {
  await page.getByLabel('Search products').fill('bicycle');
  await expect(page.getByText('No matching products')).toBeVisible();
});

test('CSS and XPath: the same element in two ways', async ({ page }) => {
  await expect(page.locator('[data-testid="product-1"] .price')).toContainText('$899');
  await expect(page.locator('xpath=//article[h2="Travel backpack"]/p[@class="price"]')).toContainText('$899');
});

test('rewrite a fragile locator', async ({ page }) => {
  await page
    .getByRole('article')
    .filter({ has: page.getByRole('heading', { name: 'Thermal mug' }) })
    .getByRole('button', { name: 'Add to cart' })
    .click();
  await expect(page.getByTestId('cart-count')).toHaveText('1');
});
