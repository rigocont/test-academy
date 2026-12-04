import { test, expect } from '@playwright/test';

test('successful login goes to products', async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Username').fill('standard');
  await page.getByLabel('Password').fill('secret123');
  await page.getByRole('button', { name: 'Log in' }).click();
  await expect(page).toHaveURL(/products/);
  await expect(page.getByTestId('current-user')).toHaveText('standard');
});

test('locked user sees an error message', async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Username').fill('locked');
  await page.getByLabel('Password').fill('secret123');
  await page.getByRole('button', { name: 'Log in' }).click();
  await expect(page.getByRole('alert')).toHaveText('This user is locked');
  await expect(page).not.toHaveURL(/products/);
});

test('wrong password shows an error message', async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Username').fill('standard');
  await page.getByLabel('Password').fill('wrong');
  await page.getByRole('button', { name: 'Log in' }).click();
  await expect(page.getByRole('alert')).toHaveText('Invalid username or password');
});

test('empty fields show that they are required', async ({ page }) => {
  await page.goto('/');
  await page.getByRole('button', { name: 'Log in' }).click();
  await expect(page.getByRole('alert')).toHaveText('Username and password are required');
});

test('logging out goes back to login', async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Username').fill('standard');
  await page.getByLabel('Password').fill('secret123');
  await page.getByRole('button', { name: 'Log in' }).click();
  await page.getByRole('button', { name: 'Log out' }).click();
  await expect(page.getByRole('heading', { name: 'Sign in' })).toBeVisible();
});
