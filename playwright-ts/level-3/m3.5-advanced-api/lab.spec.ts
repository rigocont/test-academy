import { test, expect } from '@playwright/test';
import { ErrorSchema, OrdersPageSchema, OrderSchema, ReportSchema } from './schemas';
import { getToken } from '../../level-2/framework/clients/ApiClient';
import { newOrder } from '../../level-2/framework/data/generators';
import { unsolved } from '../../level-2/framework/support';

// M3.5 Lab: contract tests and asynchronous APIs.
// First complete schemas.ts. Then solve each test.
//   npx playwright test m3.5

let headers: Record<string, string>;
test.beforeEach(async ({ request }) => {
  headers = { Authorization: `Bearer ${await getToken(request)}` };
});

test('the order list meets the contract', async ({ request }) => {
  unsolved('send GET /api/orders and check the body with OrdersPageSchema.parse(...)');
});

test('a created order meets the contract', async ({ request }) => {
  unsolved('create an order with newOrder() and check the 201 response with OrderSchema');
});

test('errors have a contract too', async ({ request }) => {
  unsolved('create an order with zip "abc"; check status 400 and the body with ErrorSchema');
});

test('the schema detects a contract change', async () => {
  // Simulates that the backend renamed "total" to "amount" and added a field.
  const newResponse = { id: 1, customer: 'Ana', zip: '06600', products: [{ id: 4, quantity: 1 }], amount: 249, status: 'pending', notes: '' };
  unsolved('check that OrderSchema.safeParse(newResponse).success is false');
  void newResponse;
});

test('an asynchronous report ends up "ready"', async ({ request }) => {
  // POST /api/reports answers 202 right away; the result arrives about 1.5 s later.
  // Do not use waitForTimeout: ask until it is ready with expect.poll.
  unsolved(
    'create a report with { status: "paid" } (expect 202), use expect.poll to query ' +
      'GET /api/reports/:id until status is "ready" (timeout 5000) and check the final body with ReportSchema',
  );
});

void [expect, ErrorSchema, OrdersPageSchema, OrderSchema, ReportSchema, newOrder];
