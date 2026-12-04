import { test, expect, request as playwrightRequest, type APIRequestContext } from '@playwright/test';
import { uniqueCustomer, newOrder } from '../framework/data/generators';

let api: APIRequestContext;

test.beforeAll(async ({ baseURL }) => {
  const anonymous = await playwrightRequest.newContext({ baseURL });
  const { token } = await (await anonymous.post('/api/login', { data: { username: 'standard', password: 'secret123' } })).json();
  await anonymous.dispose();

  api = await playwrightRequest.newContext({
    baseURL,
    extraHTTPHeaders: { Authorization: `Bearer ${token}` },
  });
});

test.afterAll(async () => {
  await api?.dispose();
});

test('the context already carries the token', async () => {
  const response = await api.get('/api/orders');
  expect(response.status()).toBe(200);
});

test('create and fetch an order', async () => {
  const data = newOrder();
  const created = await api.post('/api/orders', { data });
  expect(created.status()).toBe(201);
  const order = await created.json();
  expect(order).toMatchObject({ ...data, total: 498, status: 'pending', notes: '' });

  const fetched = await api.get(`/api/orders/${order.id}`);
  expect(await fetched.json()).toEqual(order);
});

test('pagination: perPage and total', async () => {
  const customer = uniqueCustomer('Paged');
  for (let i = 0; i < 3; i++) await api.post('/api/orders', { data: newOrder({ customer }) });

  const page1 = await (await api.get('/api/orders', { params: { customer, perPage: 2 } })).json();
  expect(page1.data).toHaveLength(2);
  expect(page1.total).toBe(3);

  const page2 = await (await api.get('/api/orders', { params: { customer, perPage: 2, page: 2 } })).json();
  expect(page2.data).toHaveLength(1);
  expect(page2.page).toBe(2);
});

test('filter by status', async () => {
  const { data } = await (await api.get('/api/orders', { params: { status: 'cancelled', perPage: 50 } })).json();
  expect(data.length).toBeGreaterThan(0);
  for (const o of data) expect(o.status).toBe('cancelled');
});

test('POST validations', async () => {
  const response = await api.post('/api/orders', { data: newOrder({ products: [] }) });
  expect(response.status()).toBe(400);
  expect(await response.json()).toEqual({ error: 'The order needs at least one product' });
});
