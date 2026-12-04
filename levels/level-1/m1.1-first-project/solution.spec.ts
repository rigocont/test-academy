import { test, expect } from '@playwright/test';

test('the login page opens', async ({ page }) => {
  await page.goto('/');
  await expect(page).toHaveTitle('QA Store | Sign in');
});

test('the login page shows the form', async ({ page }) => {
  await page.goto('/');
  await expect(page.getByRole('heading', { name: 'Sign in' })).toBeVisible();
  await expect(page.getByLabel('Username')).toBeVisible();
  await expect(page.getByLabel('Password')).toBeVisible();
});

test('TODO: the products page without a session goes back to login', async ({ page }) => {
  await page.goto('/products.html');
  await expect(page).toHaveURL(/\/$/);
});
