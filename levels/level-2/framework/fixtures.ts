import { test as base } from '@playwright/test';
import { LoginPage } from './pages/LoginPage';
import { ProductsPage } from './pages/ProductsPage';
import { CartPage } from './pages/CartPage';
import { CheckoutPage } from './pages/CheckoutPage';
import { OrdersPage } from './pages/OrdersPage';
import { OrdersClient } from './clients/OrdersClient';
import { getToken } from './clients/ApiClient';
import { unsolved } from './support';

// The framework's fixtures. Tests import `test` and `expect` from this file
// instead of '@playwright/test', and ask for what they need by name:
//
//   test('add to cart', async ({ productsPage }) => { ... });

type Fixtures = {
  /** User to log in with. Change it with test.use({ user: 'admin' }). */
  user: string;
  /** Login page already open. */
  loginPage: LoginPage;
  /** M2.3: session started through the UI and products page loaded. */
  productsPage: ProductsPage;
  /** M2.3: cart Page Object (does not navigate). */
  cartPage: CartPage;
  /** M2.3: checkout Page Object (does not navigate). */
  checkoutPage: CheckoutPage;
  /** API token for `user`. */
  token: string;
  /** Orders API client with the token already set (you complete it in M2.12). */
  orders: OrdersClient;
  /** M2.14: session started through the API, without going through the login screen, and orders page open. */
  ordersPage: OrdersPage;
};

export const test = base.extend<Fixtures>({
  user: ['standard', { option: true }],

  // Complete example: creates the Page Object, prepares it and hands it to the test with use().
  loginPage: async ({ page }, use) => {
    const loginPage = new LoginPage(page);
    await loginPage.open();
    await use(loginPage);
  },

  productsPage: async ({ page, loginPage, user }, use) => {
    unsolved('productsPage fixture: log in as `user`, wait for the page to load and hand over the page');
  },

  cartPage: async ({ page }, use) => {
    unsolved('cartPage fixture');
  },

  checkoutPage: async ({ page }, use) => {
    unsolved('checkoutPage fixture');
  },

  token: async ({ request, user }, use) => {
    await use(await getToken(request, user));
  },

  orders: async ({ request, token }, use) => {
    await use(new OrdersClient(request, token));
  },

  ordersPage: async ({ page, user, token }, use) => {
    unsolved(
      'ordersPage fixture: store `user` (as "username") and `token` in localStorage with page.addInitScript() before opening the page',
    );
  },
});

export { expect } from '@playwright/test';
