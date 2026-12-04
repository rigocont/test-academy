import { test, expect } from '@playwright/test';
import { ErrorSchema, OrdersPageSchema, OrderSchema, ReportSchema } from './schemas';
import { getToken } from '../../level-2/framework/clients/ApiClient';
import { newOrder } from '../../level-2/framework/data/generators';

let headers: Record<string, string>;
test.beforeEach(async ({ request }) => {
  headers = { Authorization: `Bearer ${await getToken(request)}` };
});

test('the order list meets the contract', async ({ request }) => {
  const response = await request.get('/api/orders', { headers });
  expect(response.status()).toBe(200);
  OrdersPageSchema.parse(await response.json());
});

test('a created order meets the contract', async ({ request }) => {
  const response = await request.post('/api/orders', { headers, data: newOrder() });
  expect(response.status()).toBe(201);
  OrderSchema.parse(await response.json());
});

test('errors have a contract too', async ({ request }) => {
  const response = await request.post('/api/orders', { headers, data: newOrder({ zip: 'abc' }) });
  expect(response.status()).toBe(400);
  ErrorSchema.parse(await response.json());
});

test('the schema detects a contract change', async () => {
  const newResponse = { id: 1, customer: 'Ana', zip: '06600', products: [{ id: 4, quantity: 1 }], amount: 249, status: 'pending', notes: '' };
  expect(OrderSchema.safeParse(newResponse).success).toBe(false);
});

test('an asynchronous report ends up "ready"', async ({ request }) => {
  const created = await request.post('/api/reports', { headers, data: { status: 'paid' } });
  expect(created.status()).toBe(202);
  const { id } = await created.json();

  await expect
    .poll(async () => (await (await request.get(`/api/reports/${id}`, { headers })).json()).status, { timeout: 5000 })
    .toBe('ready');

  const final = await (await request.get(`/api/reports/${id}`, { headers })).json();
  ReportSchema.parse(final);
  expect(final.result.orders).toBeGreaterThan(0);
});
