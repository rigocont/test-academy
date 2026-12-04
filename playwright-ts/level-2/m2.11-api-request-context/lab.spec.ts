import { test, expect, request as playwrightRequest, type APIRequestContext } from '@playwright/test';
import { unsolved } from '../framework/support';
import { uniqueCustomer, newOrder } from '../framework/data/generators';

// M2.11 APIRequestContext
// In M2.10 you repeated the Authorization header in every call. Here you create your own
// API context with a baseURL and default headers, once per file.
//   npx playwright test m2.11

let api: APIRequestContext | undefined;

test.beforeAll(async ({ baseURL }) => {
  // Example: temporary context to get the token.
  const anonymous = await playwrightRequest.newContext({ baseURL });
  const { token } = await (await anonymous.post('/api/login', { data: { username: 'standard', password: 'secret123' } })).json();
  await anonymous.dispose();

  // TODO: create `api` with playwrightRequest.newContext({ baseURL, extraHTTPHeaders: { Authorization: ... } })
  void token;
});

test.afterAll(async () => {
  await api?.dispose();
});

test('the context already carries the token', async () => {
  unsolved('with `api`, GET /api/orders without passing headers must give 200');
});

test('create and fetch an order', async () => {
  unsolved('POST with newOrder(), check 201, total 498 and status pending; then GET by id');
});

test('pagination: perPage and total', async () => {
  unsolved('create 3 orders for the same uniqueCustomer(); list with customer and perPage=2 and check 2 items, total 3; page 2 has 1');
});

test('filter by status', async () => {
  unsolved('list with status=cancelled and check that every item is cancelled');
});

test('POST validations', async () => {
  unsolved('send an order without products and check 400 with "The order needs at least one product"');
});
