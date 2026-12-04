import { test, expect } from '@playwright/test';
import { unsolved } from '../framework/support';
import { newOrder } from '../framework/data/generators';

// M2.10 REST in depth: authentication, idempotency and headers.
// Orders API: see app/orders.mjs. Every route requires  Authorization: Bearer <token>.
//   npx playwright test m2.10

test('example: login through the API returns a token', async ({ request }) => {
  const response = await request.post('/api/login', { data: { username: 'standard', password: 'secret123' } });
  expect(response.status()).toBe(200);
  expect(response.headers()['content-type']).toContain('application/json');
  const body = await response.json();
  expect(body.token).toMatch(/^tk-[0-9a-f]{24}$/);
  expect(body.username).toBe('standard');
});

test('login: wrong password is 401 and locked user is 403', async ({ request }) => {
  unsolved('check both cases and the error message of each one');
});

test('without a token, the orders API responds 401', async ({ request }) => {
  unsolved('GET /api/orders without the header, with "Bearer made-up" and with the token without the word Bearer');
});

test('GET is safe and idempotent: it changes nothing', async ({ request }) => {
  unsolved('get a token, fetch order 1 twice and check that both responses are equal');
});

test('PUT is idempotent: repeating it leaves the same result', async ({ request }) => {
  unsolved('create an order, PUT /api/orders/:id/notes twice with the same text and compare');
});

test('POST is not idempotent: repeating it creates two resources', async ({ request }) => {
  unsolved('send the same newOrder() twice and check that the ids are different');
});

test('DELETE: the second time the resource no longer exists', async ({ request }) => {
  unsolved('create an order, delete it (204) and delete it again (404)');
});
