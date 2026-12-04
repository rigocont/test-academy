import { test as base } from '@playwright/test';
import { LoginPage } from './pages/LoginPage';
import { ProductsPage } from './pages/ProductsPage';
import { CartPage } from './pages/CartPage';
import { CheckoutPage } from './pages/CheckoutPage';
import { OrdersPage } from './pages/OrdersPage';
import { OrdersClient } from './clients/OrdersClient';
import { getToken } from './clients/ApiClient';

type Fixtures = {
  user: string;
  loginPage: LoginPage;
  productsPage: ProductsPage;
  cartPage: CartPage;
  checkoutPage: CheckoutPage;
  token: string;
  orders: OrdersClient;
  ordersPage: OrdersPage;
};

export const test = base.extend<Fixtures>({
  user: ['standard', { option: true }],

  loginPage: async ({ page }, use) => {
    const loginPage = new LoginPage(page);
    await loginPage.open();
    await use(loginPage);
  },

  productsPage: async ({ page, loginPage, user }, use) => {
    await loginPage.logInAs(user);
    const productsPage = new ProductsPage(page);
    await productsPage.waitForLoad();
    await use(productsPage);
  },

  cartPage: async ({ page }, use) => {
    await use(new CartPage(page));
  },

  checkoutPage: async ({ page }, use) => {
    await use(new CheckoutPage(page));
  },

  token: async ({ request, user }, use) => {
    await use(await getToken(request, user));
  },

  orders: async ({ request, token }, use) => {
    await use(new OrdersClient(request, token));
  },

  ordersPage: async ({ page, user, token }, use) => {
    // addInitScript runs in the browser before any page loads.
    await page.addInitScript(
      ([u, t]) => {
        localStorage.setItem('username', u);
        localStorage.setItem('token', t);
      },
      [user, token],
    );
    const ordersPage = new OrdersPage(page);
    await ordersPage.open();
    await use(ordersPage);
  },
});

export { expect } from '@playwright/test';
