import { test, expect } from '@playwright/test';
import { STANDARD_STATE } from '../paths';

test.use({ storageState: STANDARD_STATE });

const ERROR_MESSAGE = 'We could not load the products';

test('shows a message if the API answers 500', async ({ page }) => {
  await page.route('**/api/products', (route) => route.fulfill({ status: 500, json: { error: 'failure' } }));
  await page.goto('/products.html');
  await expect(page.getByRole('alert')).toContainText(ERROR_MESSAGE);
});

test('shows the products the API returns', async ({ page }) => {
  await page.route('**/api/products', (route) =>
    route.fulfill({ json: [{ id: 99, name: 'Simulated product', price: 10, category: 'home' }] }),
  );
  await page.goto('/products.html');
  await expect(page.locator('article')).toHaveCount(1);
  await expect(page.locator('article h2')).toHaveText('Simulated product');
});

test('changes the real response', async ({ page }) => {
  await page.route('**/api/products', async (route) => {
    const response = await route.fetch();
    const products = await response.json();
    products[0].price = 1;
    await route.fulfill({ response, json: products });
  });
  await page.goto('/products.html');
  await expect(page.getByTestId('product-1')).toContainText('$1 MXN');
});

test('shows "Loading" while the API is slow', async ({ page }) => {
  await page.route('**/api/products', async (route) => {
    await new Promise((done) => setTimeout(done, 1500));
    await route.continue();
  });
  await page.goto('/products.html');
  await expect(page.getByText('Loading products...')).toBeVisible();
  await expect(page.locator('article')).toHaveCount(6);
  await expect(page.getByText('Loading products...')).toBeHidden();
});

test('shows a message if the network goes down', async ({ page }) => {
  await page.route('**/api/products', (route) => route.abort('failed'));
  await page.goto('/products.html');
  await expect(page.getByRole('alert')).toContainText(ERROR_MESSAGE);
});
