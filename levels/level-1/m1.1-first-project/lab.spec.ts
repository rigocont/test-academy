import { test, expect } from '@playwright/test';
import { unsolved } from '../support';

// M1.1 First Playwright project
// The first two tests are already done: run them and read them carefully.
//   npx playwright test m1.1
//   npx playwright test m1.1 --headed     (to see the browser)
//   npx playwright test m1.1 --ui         (UI mode)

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
  unsolved('go to /products.html without logging in and check that the URL ends in "/"');
});
