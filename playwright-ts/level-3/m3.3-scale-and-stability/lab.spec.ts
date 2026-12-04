import { test, expect } from '@playwright/test';
import { STANDARD_STATE } from '../paths';
import { getToken } from '../../level-2/framework/clients/ApiClient';
import { uniqueCustomer, newOrder } from '../../level-2/framework/data/generators';
import { unsolved } from '../../level-2/framework/support';

// M3.3 Lab: a suite that "passes on my machine" but fails in parallel.
// Each test comes with the problematic version commented out. Write the stable version.
// Your version must pass with:   npx playwright test m3.3 --repeat-each=5 --workers=4

test.use({ storageState: STANDARD_STATE });

test('each test creates and searches only its own data', async ({ request }) => {
  // Problematic version:
  //   await request.post('/api/orders', { headers, data: { ...newOrder(), customer: 'Fixed Customer' } });
  //   const list = await (await request.get('/api/orders?customer=Fixed Customer', { headers })).json();
  //   expect(list.total).toBe(1);   // the 2nd repetition finds 2, the 3rd finds 3...
  unsolved(
    'get a token with getToken(request), create an order with uniqueCustomer() and check that ' +
      'GET /api/orders?customer=<that name> returns total 1',
  );
});

test('wait for a state, not for time', async ({ page }) => {
  // Problematic version:
  //   await page.goto('/products.html');
  //   await page.waitForTimeout(500);                       // sometimes the API takes 700 ms
  //   expect(await page.locator('article').count()).toBe(6); // count() does not retry
  unsolved('go to /products.html and check that there are 6 articles with an assertion that retries (toHaveCount)');
});

test('do not depend on the order of the table', async ({ page, request }) => {
  // Problematic version:
  //   ... create an order ...
  //   await page.goto('/orders.html');
  //   await expect(page.locator('tbody tr').last()).toContainText('QA Customer'); // other workers also create orders
  unsolved(
    'create an order through the API with a unique customer, go to /orders.html, filter by that customer ' +
      'and check that the row with that customer shows "pending"',
  );
});

test('split the steps with test.step so the report is readable', async ({ request }) => {
  // In a report with 500 tests, "expect(received).toBe(expected)" says nothing.
  // With test.step the report shows the business step where it failed.
  unsolved(
    'in a test.step "create order" create an order through the API; in a test.step "pay order" change it to paid ' +
      'with PATCH; in a test.step "check status" get the order and check status "paid"',
  );
});

// So TypeScript does not flag the unused imports while you solve the lab.
void [expect, getToken, uniqueCustomer, newOrder];
