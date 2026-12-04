import { test, expect } from '../framework/fixtures';

// Code smells in the original and how they were solved:
// - Names "test1"/"test2": they do not say what they check → names that describe the behavior.
// - One giant test that checks cart, total and checkout → three independent tests.
// - Login copied into every test → productsPage fixture.
// - Hand-built URL → baseURL (used by the Page Objects).
// - waitForTimeout → web-first assertions and the fixture's waitForLoad().
// - nth-child and structural CSS selectors → Page Objects with locators by role and name.
// - expect(await x.textContent()) → expect(locator).toHaveText(), which waits.
// - Magic data ("ul li:nth-child(4)" was the mug) → explicit product names.

test.describe('Cart', () => {
  test('adding products increases the counter', async ({ productsPage }) => {
    await productsPage.add('Thermal mug', 'Thermal mug', 'Notebook');
    await expect(productsPage.header.cartCount).toHaveText('3');
  });

  test('groups by product and calculates the total', async ({ productsPage, cartPage }) => {
    await productsPage.add('Thermal mug', 'Thermal mug', 'Notebook');
    await productsPage.header.goToCart();
    await expect(cartPage.rows).toHaveCount(2);
    await expect(cartPage.total).toHaveText('$597 MXN');
  });
});

test.describe('Checkout', () => {
  test.beforeEach(async ({ productsPage, cartPage }) => {
    await productsPage.add('Thermal mug');
    await productsPage.header.goToCart();
    await cartPage.checkout();
  });

  test('3-digit zip code shows an error', async ({ checkoutPage }) => {
    await checkoutPage.placeOrder({ firstName: 'Ana', lastName: 'López', zip: '123' });
    await expect(checkoutPage.error).toHaveText('Zip code must have 5 digits');
  });

  test('with valid data confirms the order', async ({ checkoutPage }) => {
    await checkoutPage.placeOrder({ firstName: 'Ana', lastName: 'López', zip: '06600' });
    await expect(checkoutPage.confirmation).toBeVisible();
  });
});

test.describe('Catalog', () => {
  test('filtering by Electronics shows 2 products', async ({ productsPage }) => {
    await productsPage.filterByCategory('Electronics');
    await expect(productsPage.cards).toHaveCount(2);
  });

  test('a search with no matches shows the message', async ({ page, productsPage }) => {
    await productsPage.search('xyz');
    await expect(page.getByText('No matching products')).toBeVisible();
  });
});
