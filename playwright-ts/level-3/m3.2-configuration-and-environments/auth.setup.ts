import { test as setup, expect } from '@playwright/test';
import { STANDARD_STATE } from '../paths';

// "level-3-setup" project (see playwright.config.ts). It runs ONCE before the Level 3
// tests: it logs in through the UI and saves cookies and localStorage in a file.
// The tests that use that file start with the session already open.
// This file is already complete.

setup('log in as standard', async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Username').fill('standard');
  await page.getByLabel('Password').fill('secret123');
  await page.getByRole('button', { name: 'Log in' }).click();
  await expect(page).toHaveURL(/products/);
  await page.context().storageState({ path: STANDARD_STATE });
});
