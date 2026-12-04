import { test, expect } from '@playwright/test';
import { unsolved } from '../support';

// M1.2 Anatomy of a test
// Automate these login test cases. Use the Arrange-Act-Assert structure:
//   Arrange: go to the page.   Act: fill in and submit.   Assert: check the result.
// Users: standard, locked, slow. Password: secret123.
//   npx playwright test m1.2

test('successful login goes to products', async ({ page }) => {
  // Arrange
  await page.goto('/');
  // Act
  await page.getByLabel('Username').fill('standard');
  await page.getByLabel('Password').fill('secret123');
  await page.getByRole('button', { name: 'Log in' }).click();
  // Assert
  await expect(page).toHaveURL(/products/);
  await expect(page.getByTestId('current-user')).toHaveText('standard');
});

test('locked user sees an error message', async ({ page }) => {
  unsolved('log in with "locked" and check the message "This user is locked"');
});

test('wrong password shows an error message', async ({ page }) => {
  unsolved('use a wrong password and check "Invalid username or password"');
});

test('empty fields show that they are required', async ({ page }) => {
  unsolved('click Log in without filling anything and check "Username and password are required"');
});

test('logging out goes back to login', async ({ page }) => {
  unsolved('log in, click "Log out" and check that you are back at login');
});
