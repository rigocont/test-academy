import { expect, type Page } from '@playwright/test';

/**
 * Marks a lab test you have not solved yet.
 * Delete the call to unsolved() when you write your code.
 */
export function unsolved(instruction: string): never {
  throw new Error(`Unsolved: ${instruction}`);
}

/**
 * Logs in to the practice store through the UI.
 * Used in the labs from M1.3 onwards so the login is not repeated in every test.
 * In Level 2 this is replaced by fixtures and storageState.
 */
export async function logIn(page: Page, username = 'standard', password = 'secret123') {
  await page.goto('/');
  await page.getByLabel('Username').fill(username);
  await page.getByLabel('Password').fill(password);
  await page.getByRole('button', { name: 'Log in' }).click();
  await expect(page).toHaveURL(/products/);
}
