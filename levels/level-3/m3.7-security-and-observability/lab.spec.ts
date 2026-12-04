import { test, expect } from '@playwright/test';
import { STANDARD_STATE } from '../paths';
import { getToken } from '../../level-2/framework/clients/ApiClient';
import { uniqueCustomer, newOrder } from '../../level-2/framework/data/generators';
import { unsolved } from '../../level-2/framework/support';

// M3.7 Lab: basic security and observability tests.
// These tests do NOT replace a security audit. They cover the mistakes a QA
// can catch on every PR: unprotected routes, unescaped data and fields the client must not control.
//   npx playwright test m3.7

const PROTECTED_ROUTES = [
  { method: 'GET', route: '/api/orders' },
  { method: 'POST', route: '/api/orders' },
  { method: 'PATCH', route: '/api/orders/1' },
  { method: 'DELETE', route: '/api/orders/1' },
  { method: 'POST', route: '/api/reports' },
];

// TODO: generate TWO tests per route (no token and invalid token) with a for over PROTECTED_ROUTES.
//       Use request.fetch(route, { method, headers }) and check status 401.
test('authorization matrix', async () => {
  unsolved('replace this test with the tests generated from PROTECTED_ROUTES');
});

test('a locked user does not get a token', async ({ request }) => {
  unsolved('send POST /api/login with username "locked" and password "secret123"; check status 403');
});

test('the client cannot set status or total (mass assignment)', async ({ request }) => {
  unsolved(
    'create an order also sending status "delivered", total 1 and id 99999; check that the response has ' +
      'status "pending", a total other than 1 and an id other than 99999',
  );
});

test.describe('in the interface', () => {
  test.use({ storageState: STANDARD_STATE });

  test('the customer name is shown as text, not as HTML (XSS)', async ({ page, request }) => {
    // An order whose customer contains HTML. If the page inserts it without escaping, the script runs.
    const suffix = uniqueCustomer('X');
    const customer = `<img src=x onerror=window.xss=1>${suffix}`;
    unsolved(
      'create the order through the API with that customer, go to /orders.html, filter by the suffix, check that ' +
        'the cell shows the literal text "<img" and that page.evaluate(() => (window as any).xss) is undefined',
    );
    void [customer, suffix];
  });
});

test('every response has a correlation id', async ({ request }) => {
  // With X-Request-Id you can search the server logs for the exact request that failed.
  unsolved(
    'send GET /health with the header X-Request-Id "test-123" and check that the response returns it; ' +
      'without the header, check that the response has an id in UUID format',
  );
});

void [expect, getToken, newOrder, PROTECTED_ROUTES];
