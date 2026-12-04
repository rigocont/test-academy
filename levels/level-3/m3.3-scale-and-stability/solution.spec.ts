import { test, expect } from '@playwright/test';
import { STANDARD_STATE } from '../paths';
import { getToken } from '../../level-2/framework/clients/ApiClient';
import { uniqueCustomer, newOrder } from '../../level-2/framework/data/generators';

test.use({ storageState: STANDARD_STATE });

test('each test creates and searches only its own data', async ({ request }) => {
  const headers = { Authorization: `Bearer ${await getToken(request)}` };
  const customer = uniqueCustomer();
  const created = await request.post('/api/orders', { headers, data: newOrder({ customer }) });
  expect(created.status()).toBe(201);
  const list = await (await request.get('/api/orders', { headers, params: { customer } })).json();
  expect(list.total).toBe(1);
});

test('wait for a state, not for time', async ({ page }) => {
  await page.goto('/products.html');
  await expect(page.locator('article')).toHaveCount(6);
});

test('do not depend on the order of the table', async ({ page, request }) => {
  const headers = { Authorization: `Bearer ${await getToken(request)}` };
  const customer = uniqueCustomer();
  await request.post('/api/orders', { headers, data: newOrder({ customer }) });
  await page.goto('/orders.html');
  // Wait for the initial load: if you filter before it, that response can arrive later and overwrite your filter.
  await expect(page.locator('tbody tr').first()).toBeVisible();
  await page.getByLabel('Search customer').fill(customer);
  const row = page.getByRole('row').filter({ hasText: customer });
  await expect(row).toHaveCount(1);
  await expect(row).toContainText('pending');
});

test('split the steps with test.step so the report is readable', async ({ request }) => {
  const headers = { Authorization: `Bearer ${await getToken(request)}` };
  const id = await test.step('create order', async () => {
    const response = await request.post('/api/orders', { headers, data: newOrder() });
    expect(response.status()).toBe(201);
    return (await response.json()).id as number;
  });
  await test.step('pay order', async () => {
    const response = await request.patch(`/api/orders/${id}`, { headers, data: { status: 'paid' } });
    expect(response.status()).toBe(200);
  });
  await test.step('check status', async () => {
    const order = await (await request.get(`/api/orders/${id}`, { headers })).json();
    expect(order.status).toBe('paid');
  });
});
