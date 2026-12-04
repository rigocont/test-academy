import { test, expect } from '@playwright/test';
import { STANDARD_STATE } from '../paths';
import { unsolved } from '../../level-2/framework/support';

// M3.6 Lab: simulate the backend with page.route().
// Each test intercepts GET /api/products BEFORE opening /products.html.
//   npx playwright test m3.6
//
// Remember: a mock tests how the interface REACTS. It does not test that the backend works.
// That is why, besides these tests, you keep at least one end-to-end test without mocks.

test.use({ storageState: STANDARD_STATE });

test('shows a message if the API answers 500', async ({ page }) => {
  unsolved(
    'use page.route("**/api/products", ...) to answer status 500; open /products.html and check ' +
      'that the alert says "We could not load the products"',
  );
});

test('shows the products the API returns', async ({ page }) => {
  unsolved(
    'answer with route.fulfill({ json: [...] }) a single product { id: 99, name: "Simulated product", ' +
      'price: 10, category: "home" }; check that there is 1 article and its heading says "Simulated product"',
  );
});

test('changes the real response', async ({ page }) => {
  unsolved(
    'use route.fetch() to get the real response, change the price of product 1 to 1 and answer with ' +
      'route.fulfill({ response, json }); check that product 1 shows "$1 MXN"',
  );
});

test('shows "Loading" while the API is slow', async ({ page }) => {
  unsolved(
    'in the route wait 1500 ms before route.continue(); check that "Loading products..." is visible ' +
      'and then disappears when the 6 products arrive',
  );
});

test('shows a message if the network goes down', async ({ page }) => {
  unsolved('use route.abort("failed") and check the same error message');
});

void expect;
