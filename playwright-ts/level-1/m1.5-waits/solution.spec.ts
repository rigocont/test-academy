import { test, expect } from '@playwright/test';
import { logIn } from '../support';

test('the products load after a slow API call', async ({ page }) => {
  await logIn(page);
  await expect(page.getByText('Loading products...')).toBeHidden();
  await expect(page.getByRole('article')).toHaveCount(6);
});

test('the "slow" user takes a while to log in', async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Username').fill('slow');
  await page.getByLabel('Password').fill('secret123');
  await page.getByRole('button', { name: 'Log in' }).click();
  await expect(page).toHaveURL(/products/);
});

test('FLAKY TEST: the sales report', async ({ page }) => {
  await logIn(page);
  await page.getByRole('link', { name: 'Reports' }).click();
  await page.getByRole('button', { name: 'Generate sales report' }).click();
  await expect(page.getByRole('status')).toHaveText('Report ready');
});

test('wait for a network response', async ({ page }) => {
  await logIn(page);
  const responsePromise = page.waitForResponse('**/api/products');
  await page.reload();
  const response = await responsePromise;
  expect(response.status()).toBe(200);
});
