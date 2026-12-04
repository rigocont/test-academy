import { test, expect, type Page } from '@playwright/test';
import { logIn } from '../support';

async function fillForm(page: Page, data: { firstName?: string; lastName?: string; zip?: string }) {
  if (data.firstName) await page.getByLabel('First name').fill(data.firstName);
  if (data.lastName) await page.getByLabel('Last name').fill(data.lastName);
  if (data.zip) await page.getByLabel('Zip code').fill(data.zip);
  await page.getByRole('button', { name: 'Place order' }).click();
}

test.describe('Checkout', () => {
  test.beforeEach(async ({ page }) => {
    await logIn(page);
    await page
      .getByRole('article')
      .filter({ has: page.getByRole('heading', { name: 'Thermal mug' }) })
      .getByRole('button', { name: 'Add to cart' })
      .click();
    await page.getByRole('link', { name: /Cart/ }).click();
    await page.getByRole('link', { name: 'Checkout' }).click();
  });

  test('with valid data confirms the order and empties the cart', async ({ page }) => {
    await fillForm(page, { firstName: 'Ana', lastName: 'López', zip: '06600' });
    await expect(page.getByRole('heading', { name: 'Thank you for your purchase!' })).toBeVisible();
    await expect(page.getByTestId('order-number')).toHaveText(/^QA-\d{6}$/);
    await expect(page.getByTestId('cart-count')).toHaveText('0');
  });

  test.describe('form validations', () => {
    test('empty first name shows an error', async ({ page }) => {
      await fillForm(page, { lastName: 'López', zip: '06600' });
      await expect(page.getByRole('alert')).toHaveText('First name is required');
    });

    test('empty last name shows an error', async ({ page }) => {
      await fillForm(page, { firstName: 'Ana', zip: '06600' });
      await expect(page.getByRole('alert')).toHaveText('Last name is required');
    });

    test('4-digit zip code shows an error', async ({ page }) => {
      await fillForm(page, { firstName: 'Ana', lastName: 'López', zip: '0660' });
      await expect(page.getByRole('alert')).toHaveText('Zip code must have 5 digits');
    });
  });
});
