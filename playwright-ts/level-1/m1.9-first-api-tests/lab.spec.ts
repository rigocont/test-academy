import { test, expect } from '@playwright/test';
import { unsolved } from '../support';

// M1.9 First API tests
// The `request` fixture makes HTTP calls without opening the browser. It uses the same baseURL.
// Automate the endpoints you documented in M0.9 here.
//   npx playwright test m1.9

interface Product {
  id: number;
  name: string;
  price: number;
  category: string;
}

// The tests in this file create and delete users on the same server.
// That is why they run serially (one after the other) and each one resets the data at the start.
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
  unsolved('request /api/products, check toBeOK() and that the list has 6 products');
});

test('GET with a query param', async ({ request }) => {
  unsolved('request /api/products?category=home and check that every product is "home"');
});

test('GET a product that does not exist', async ({ request }) => {
  unsolved('request /api/products/999, check status 404 and the error message in the body');
});

test('POST creates a user', async ({ request }) => {
  unsolved('create a user with name and email, check 201 and that the response has an id and the same data');
});

test('POST with an invalid email', async ({ request }) => {
  unsolved('send an email without @, check 400 and { error: "Email is not valid" }');
});

test('DELETE removes a user', async ({ request }) => {
  unsolved('create a user, delete it, check 204 and that a GET to that id gives 404');
});
