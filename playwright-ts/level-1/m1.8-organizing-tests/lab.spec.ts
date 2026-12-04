import { test, expect, type Page } from '@playwright/test';
import { logIn, unsolved } from '../support';

// M1.8 Organizing tests
// This checkout suite works, but it is messy: the same setup is repeated
// in every test and the names do not say what they check.
//
// Your task:
//   1. Group everything in a test.describe('Checkout', ...).
//   2. Move the repeated setup to a test.beforeEach.
//   3. Use a nested test.describe for the form validations.
//   4. Rename the tests so they say what they expect ("4-digit zip code shows an error").
//   5. Add the missing test: empty last name.
//   npx playwright test m1.8

async function goToCheckout(page: Page) {
  await logIn(page);
  await page
    .getByRole('article')
    .filter({ has: page.getByRole('heading', { name: 'Thermal mug' }) })
    .getByRole('button', { name: 'Add to cart' })
    .click();
  await page.getByRole('link', { name: /Cart/ }).click();
  await page.getByRole('link', { name: 'Checkout' }).click();
}

test('test 1', async ({ page }) => {
  await goToCheckout(page);
  await page.getByLabel('First name').fill('Ana');
  await page.getByLabel('Last name').fill('López');
  await page.getByLabel('Zip code').fill('06600');
  await page.getByRole('button', { name: 'Place order' }).click();
  await expect(page.getByRole('heading', { name: 'Thank you for your purchase!' })).toBeVisible();
});

test('test 2', async ({ page }) => {
  await goToCheckout(page);
  await page.getByLabel('Last name').fill('López');
  await page.getByLabel('Zip code').fill('06600');
  await page.getByRole('button', { name: 'Place order' }).click();
  await expect(page.getByRole('alert')).toHaveText('First name is required');
});

test('test 3', async ({ page }) => {
  await goToCheckout(page);
  await page.getByLabel('First name').fill('Ana');
  await page.getByLabel('Last name').fill('López');
  await page.getByLabel('Zip code').fill('0660');
  await page.getByRole('button', { name: 'Place order' }).click();
  await expect(page.getByRole('alert')).toHaveText('Zip code must have 5 digits');
});

test('test 4', async ({ page }) => {
  unsolved('reorganize this file following the instructions above and add the empty last name test');
});
