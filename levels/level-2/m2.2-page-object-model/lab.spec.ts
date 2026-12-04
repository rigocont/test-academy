import { test, expect } from '@playwright/test';
import { LoginPage } from '../framework/pages/LoginPage';
import { ProductsPage } from '../framework/pages/ProductsPage';
import { CartPage } from '../framework/pages/CartPage';
import { CheckoutPage } from '../framework/pages/CheckoutPage';

// M2.2 Page Object Model
// These tests ARE ALREADY WRITTEN. Your job is to complete the Page Objects in
// framework/pages/ (LoginPage, ProductsPage, CartPage, CheckoutPage)
// until all of them pass. Notice what you gain: the tests do not have a single locator.
//   npx playwright test m2.2

test.describe('Login', () => {
  test('locked user sees the error', async ({ page }) => {
    const login = new LoginPage(page);
    await login.open();
    await login.logIn('locked');
    await expect(login.errorMessage).toHaveText('This user is locked');
  });

  test('standard user reaches products', async ({ page }) => {
    const login = new LoginPage(page);
    await login.open();
    await login.logInAs('standard');
    await expect(login.header.currentUser).toHaveText('standard');
  });
});

test.describe('Purchase', () => {
  test.beforeEach(async ({ page }) => {
    const login = new LoginPage(page);
    await login.open();
    await login.logInAs('standard');
  });

  test('search and filter products', async ({ page }) => {
    const products = new ProductsPage(page);
    await products.waitForLoad();
    await expect(products.cards).toHaveCount(6);
    await products.filterByCategory('Home');
    await expect(products.cards).toHaveCount(2);
    await products.search('mug');
    await expect(products.cards).toHaveCount(1);
    await expect(products.card('Thermal mug')).toBeVisible();
  });

  test('the cart adds up quantities and total', async ({ page }) => {
    const products = new ProductsPage(page);
    await products.add('Thermal mug', 'Thermal mug', 'Notebook');
    await expect(products.header.cartCount).toHaveText('3');

    await products.header.goToCart();
    const cart = new CartPage(page);
    await expect(cart.rows).toHaveCount(2);
    await expect(cart.row('Thermal mug')).toContainText('2');
    await expect(cart.total).toHaveText('$597 MXN');

    await cart.remove('Thermal mug');
    await expect(cart.rows).toHaveCount(1);
    await expect(cart.total).toHaveText('$99 MXN');
  });

  test('full checkout', async ({ page }) => {
    const products = new ProductsPage(page);
    await products.add('Travel backpack');
    await products.header.goToCart();
    await new CartPage(page).checkout();

    const checkout = new CheckoutPage(page);
    await checkout.placeOrder({ firstName: 'Ana', lastName: 'López', zip: '0660' });
    await expect(checkout.error).toHaveText('Zip code must have 5 digits');
    await checkout.placeOrder({ zip: '06600' });
    await expect(checkout.confirmation).toBeVisible();
    await expect(checkout.orderNumber).toHaveText(/^QA-\d{6}$/);
  });

  test('emptying the cart shows the message', async ({ page }) => {
    const products = new ProductsPage(page);
    await products.add('Notebook');
    await products.header.goToCart();
    const cart = new CartPage(page);
    await cart.remove('Notebook');
    await expect(cart.emptyMessage).toBeVisible();
  });
});
