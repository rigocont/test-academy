import { test, expect } from '@playwright/test';
import { STANDARD_STATE } from '../paths';
import { getToken } from '../../level-2/framework/clients/ApiClient';
import { uniqueCustomer, newOrder } from '../../level-2/framework/data/generators';

const PROTECTED_ROUTES = [
  { method: 'GET', route: '/api/orders' },
  { method: 'POST', route: '/api/orders' },
  { method: 'PATCH', route: '/api/orders/1' },
  { method: 'DELETE', route: '/api/orders/1' },
  { method: 'POST', route: '/api/reports' },
];

for (const { method, route } of PROTECTED_ROUTES) {
  test(`${method} ${route} without a token answers 401`, async ({ request }) => {
    const response = await request.fetch(route, { method });
    expect(response.status()).toBe(401);
  });

  test(`${method} ${route} with an invalid token answers 401`, async ({ request }) => {
    const response = await request.fetch(route, { method, headers: { Authorization: 'Bearer made-up' } });
    expect(response.status()).toBe(401);
  });
}

test('a locked user does not get a token', async ({ request }) => {
  const response = await request.post('/api/login', { data: { username: 'locked', password: 'secret123' } });
  expect(response.status()).toBe(403);
});

test('the client cannot set status or total (mass assignment)', async ({ request }) => {
  const headers = { Authorization: `Bearer ${await getToken(request)}` };
  const response = await request.post('/api/orders', {
    headers,
    data: { ...newOrder(), status: 'delivered', total: 1, id: 99999 },
  });
  expect(response.status()).toBe(201);
  const order = await response.json();
  expect(order.status).toBe('pending');
  expect(order.total).not.toBe(1);
  expect(order.id).not.toBe(99999);
});

test.describe('in the interface', () => {
  test.use({ storageState: STANDARD_STATE });

  test('the customer name is shown as text, not as HTML (XSS)', async ({ page, request }) => {
    const suffix = uniqueCustomer('X');
    const customer = `<img src=x onerror=window.xss=1>${suffix}`;
    const headers = { Authorization: `Bearer ${await getToken(request)}` };
    await request.post('/api/orders', { headers, data: newOrder({ customer }) });

    await page.goto('/orders.html');
    await expect(page.locator('tbody tr').first()).toBeVisible();
    await page.getByLabel('Search customer').fill(suffix);
    const row = page.getByRole('row').filter({ hasText: '<img' });
    await expect(row).toHaveCount(1);
    expect(await page.evaluate(() => (window as unknown as { xss?: number }).xss)).toBeUndefined();
  });
});

test('every response has a correlation id', async ({ request }) => {
  const withId = await request.get('/health', { headers: { 'X-Request-Id': 'test-123' } });
  expect(withId.headers()['x-request-id']).toBe('test-123');

  const withoutId = await request.get('/health');
  expect(withoutId.headers()['x-request-id']).toMatch(/^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$/);
});
