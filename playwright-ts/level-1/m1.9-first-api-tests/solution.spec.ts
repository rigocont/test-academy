import { test, expect } from '@playwright/test';

interface Product {
  id: number;
  name: string;
  price: number;
  category: string;
}

interface User {
  id: number;
  name: string;
  email: string;
  role: string;
}

test.describe.configure({ mode: 'serial' });

test.beforeEach(async ({ request }) => {
  await request.post('/api/reset');
});

test('example: GET a product', async ({ request }) => {
  const response = await request.get('/api/products/3');
  expect(response.status()).toBe(200);
  const product: Product = await response.json();
  expect(product.name).toBe('Wireless headphones');
  expect(product.price).toBe(1299);
});

test('GET the product list', async ({ request }) => {
  const response = await request.get('/api/products');
  await expect(response).toBeOK();
  const products: Product[] = await response.json();
  expect(products).toHaveLength(6);
});

test('GET with a query param', async ({ request }) => {
  const response = await request.get('/api/products', { params: { category: 'home' } });
  await expect(response).toBeOK();
  const products: Product[] = await response.json();
  expect(products.length).toBeGreaterThan(0);
  for (const p of products) expect(p.category).toBe('home');
});

test('GET a product that does not exist', async ({ request }) => {
  const response = await request.get('/api/products/999');
  expect(response.status()).toBe(404);
  expect(await response.json()).toEqual({ error: 'Product not found' });
});

test('POST creates a user', async ({ request }) => {
  const data = { name: 'Rosa Díaz', email: 'rosa@example.com' };
  const response = await request.post('/api/users', { data });
  expect(response.status()).toBe(201);
  const user: User = await response.json();
  expect(user.id).toEqual(expect.any(Number));
  expect(user).toMatchObject({ ...data, role: 'qa' });
});

test('POST with an invalid email', async ({ request }) => {
  const response = await request.post('/api/users', { data: { name: 'Rosa', email: 'rosa-example.com' } });
  expect(response.status()).toBe(400);
  expect(await response.json()).toEqual({ error: 'Email is not valid' });
});

test('DELETE removes a user', async ({ request }) => {
  const created: User = await (await request.post('/api/users', { data: { name: 'Temporary', email: 't@example.com' } })).json();
  const deleted = await request.delete(`/api/users/${created.id}`);
  expect(deleted.status()).toBe(204);
  const lookup = await request.get(`/api/users/${created.id}`);
  expect(lookup.status()).toBe(404);
});
