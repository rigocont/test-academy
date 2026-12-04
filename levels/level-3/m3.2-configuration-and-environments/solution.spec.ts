import { test, expect } from '@playwright/test';
import { STANDARD_STATE } from '../paths';

test.use({ storageState: STANDARD_STATE });

test('starts with the session open', async ({ page }) => {
  await page.goto('/products.html');
  await expect(page.getByTestId('current-user')).toHaveText('standard');
});

test('the session includes the API token', async ({ page }) => {
  await page.goto('/orders.html');
  await expect(page.getByRole('table', { name: 'Orders' }).locator('tbody tr').first()).toBeVisible();
});

test.describe('without a session', () => {
  test.use({ storageState: { cookies: [], origins: [] } });

  test('products without a session goes back to the login', async ({ page }) => {
    await page.goto('/products.html');
    await expect(page.getByRole('heading', { name: 'Sign in' })).toBeVisible();
  });
});
