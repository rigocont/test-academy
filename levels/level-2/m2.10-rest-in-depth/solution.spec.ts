import { test, expect, type APIRequestContext } from '@playwright/test';
import { newOrder } from '../framework/data/generators';

async function token(request: APIRequestContext) {
  const response = await request.post('/api/login', { data: { username: 'standard', password: 'secret123' } });
  return (await response.json()).token as string;
}

test('example: login through the API returns a token', async ({ request }) => {
  const response = await request.post('/api/login', { data: { username: 'standard', password: 'secret123' } });
  expect(response.status()).toBe(200);
  expect(response.headers()['content-type']).toContain('application/json');
  const body = await response.json();
  expect(body.token).toMatch(/^tk-[0-9a-f]{24}$/);
  expect(body.username).toBe('standard');
});

test('login: wrong password is 401 and locked user is 403', async ({ request }) => {
  const wrong = await request.post('/api/login', { data: { username: 'standard', password: 'other' } });
  expect(wrong.status()).toBe(401);
  expect(await wrong.json()).toEqual({ error: 'Invalid username or password' });

  const locked = await request.post('/api/login', { data: { username: 'locked', password: 'secret123' } });
  expect(locked.status()).toBe(403);
  expect(await locked.json()).toEqual({ error: 'This user is locked' });
});

test('without a token, the orders API responds 401', async ({ request }) => {
  const t = await token(request);
  const variants: Record<string, string>[] = [{}, { Authorization: 'Bearer made-up' }, { Authorization: t }];
  for (const headers of variants) {
    const response = await request.get('/api/orders', { headers });
    expect(response.status(), JSON.stringify(headers)).toBe(401);
  }
});

test('GET is safe and idempotent: it changes nothing', async ({ request }) => {
  const headers = { Authorization: `Bearer ${await token(request)}` };
  const first = await (await request.get('/api/orders/1', { headers })).json();
  const second = await (await request.get('/api/orders/1', { headers })).json();
  expect(second).toEqual(first);
});

test('PUT is idempotent: repeating it leaves the same result', async ({ request }) => {
  const headers = { Authorization: `Bearer ${await token(request)}` };
  const order = await (await request.post('/api/orders', { headers, data: newOrder() })).json();
  const path = `/api/orders/${order.id}/notes`;
  const first = await request.put(path, { headers, data: { notes: 'Leave at reception' } });
  const second = await request.put(path, { headers, data: { notes: 'Leave at reception' } });
  expect(first.status()).toBe(200);
  expect(second.status()).toBe(200);
  expect(await second.json()).toEqual(await first.json());
});

test('POST is not idempotent: repeating it creates two resources', async ({ request }) => {
  const headers = { Authorization: `Bearer ${await token(request)}` };
  const data = newOrder();
  const a = await (await request.post('/api/orders', { headers, data })).json();
  const b = await (await request.post('/api/orders', { headers, data })).json();
  expect(a.id).not.toBe(b.id);
});

test('DELETE: the second time the resource no longer exists', async ({ request }) => {
  const headers = { Authorization: `Bearer ${await token(request)}` };
  const order = await (await request.post('/api/orders', { headers, data: newOrder() })).json();
  expect((await request.delete(`/api/orders/${order.id}`, { headers })).status()).toBe(204);
  expect((await request.delete(`/api/orders/${order.id}`, { headers })).status()).toBe(404);
});
