import { test, expect } from '../framework/fixtures';

// M2.6 Exceptions and debugging
// The 5 tests in this file FAIL and each one has a different error.
// Do not fix them by eye: find the cause with the tools and write it in your PR.
//
//   npx playwright test m2.6                      → read each one's error
//   npx playwright show-trace test-results/.../trace.zip
//   npx playwright test m2.6 -g "cart" --debug    → step by step
//
// For each test write down: what the error says, what you saw in the trace, what the cause was,
// and classify it: test error, data, synchronization or app bug?

// Actions fail after 5 s instead of waiting for the whole test timeout.
test.use({ actionTimeout: 5_000 });

test('1. add a product to the cart', async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Username').fill('standard');
  await page.getByLabel('Password').fill('secret123');
  await page.getByRole('button', { name: 'Log in' }).click();
  await page.getByRole('button', { name: 'Add to cart' }).click();
  await expect(page.getByTestId('cart-count')).toHaveText('1');
});

test('2. the total of two mugs', async ({ productsPage, cartPage }) => {
  await productsPage.add('Thermal mug', 'Thermal mug');
  await productsPage.header.goToCart();
  await expect(cartPage.total).toHaveText('$498');
});

test('3. the products page calls the API', async ({ page, productsPage }) => {
  const response = await page.waitForResponse('**/api/products', { timeout: 5_000 });
  await page.reload();
  expect(response.ok()).toBe(true);
});

test('4. empty the cart from Tools', async ({ page, productsPage }) => {
  await productsPage.add('Notebook');
  await productsPage.header.goTo('Tools');
  await page.getByRole('button', { name: 'Empty cart' }).click();
  await expect(page.getByText('Cart emptied')).toBeVisible();
  await expect(productsPage.header.cartCount).toHaveText('0');
});

test('5. send a question to support', async ({ page, productsPage }) => {
  await productsPage.header.goTo('Tools');
  await page.getByLabel('Your question').fill('My order has not arrived');
  await page.getByRole('button', { name: 'Send question' }).click();
  await expect(page.getByText(/We received your question/)).toBeVisible();
});
