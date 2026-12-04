import { test, expect } from '../framework/fixtures';

// Causes:
// 1. Strict mode violation: there are 6 "Add to cart" buttons. You have to pick the one for a product.
// 2. The test assumed the wrong format: the total includes the currency ("$498 MXN"). Test error.
// 3. waitForResponse was awaited BEFORE reload(): the test waits for a response
//    that never arrives because the reload has not happened yet. Keep the promise, reload and then wait.
// 4. Playwright dismisses dialogs nobody handles: the confirm was cancelled. The dialog must be accepted.
// 5. The form is inside an iframe: you have to search inside the frame, not in the page.

test.use({ actionTimeout: 5_000 });

test('1. add a product to the cart', async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Username').fill('standard');
  await page.getByLabel('Password').fill('secret123');
  await page.getByRole('button', { name: 'Log in' }).click();
  await page
    .getByRole('article')
    .filter({ has: page.getByRole('heading', { name: 'Thermal mug' }) })
    .getByRole('button', { name: 'Add to cart' })
    .click();
  await expect(page.getByTestId('cart-count')).toHaveText('1');
});

test('2. the total of two mugs', async ({ productsPage, cartPage }) => {
  await productsPage.add('Thermal mug', 'Thermal mug');
  await productsPage.header.goToCart();
  await expect(cartPage.total).toHaveText('$498 MXN');
});

test('3. the products page calls the API', async ({ page, productsPage }) => {
  const responsePromise = page.waitForResponse('**/api/products', { timeout: 5_000 });
  await page.reload();
  const response = await responsePromise;
  expect(response.ok()).toBe(true);
});

test('4. empty the cart from Tools', async ({ page, productsPage }) => {
  await productsPage.add('Notebook');
  await productsPage.header.goTo('Tools');
  page.once('dialog', (dialog) => dialog.accept());
  await page.getByRole('button', { name: 'Empty cart' }).click();
  await expect(page.getByText('Cart emptied')).toBeVisible();
  await expect(productsPage.header.cartCount).toHaveText('0');
});

test('5. send a question to support', async ({ page, productsPage }) => {
  await productsPage.header.goTo('Tools');
  const support = page.getByTitle('Support').contentFrame();
  await support.getByLabel('Your question').fill('My order has not arrived');
  await support.getByRole('button', { name: 'Send question' }).click();
  await expect(support.getByText(/We received your question/)).toBeVisible();
});
