import { test, expect } from '../framework/fixtures';
import { uniqueCustomer, newOrder } from '../framework/data/generators';

// M2.12 Reusable API utilities
// These tests ARE ALREADY WRITTEN. Complete framework/clients/OrdersClient.ts.
// The `orders` fixture already hands you an OrdersClient with the token set.
// Compare with M2.11: here the tests know nothing about paths, headers or JSON.
//   npx playwright test m2.12

test('createOk returns the typed order', async ({ orders }) => {
  const order = await orders.createOk(newOrder());
  expect(order.status).toBe('pending');
  expect(order.total).toBe(498);
});

test('get an existing order and one that does not exist', async ({ orders }) => {
  const order = await orders.createOk(newOrder());
  expect(await (await orders.getOne(order.id)).json()).toEqual(order);
  expect((await orders.getOne(999_999)).status()).toBe(404);
});

test('listOk with filters', async ({ orders }) => {
  const customer = uniqueCustomer('List');
  await orders.createOk(newOrder({ customer }));
  await orders.createOk(newOrder({ customer }));
  const page = await orders.listOk({ customer, perPage: 1 });
  expect(page.total).toBe(2);
  expect(page.data).toHaveLength(1);
  expect(page.data[0].customer).toBe(customer);
});

test('change status: happy path', async ({ orders }) => {
  const { id } = await orders.createOk(newOrder());
  await orders.changeStatusOk(id, 'paid');
  await orders.changeStatusOk(id, 'shipped');
  const delivered = await orders.changeStatusOk(id, 'delivered');
  expect(delivered.status).toBe('delivered');
});

test('change status: an invalid transition returns 409', async ({ orders }) => {
  const { id } = await orders.createOk(newOrder());
  const response = await orders.changeStatus(id, 'delivered');
  expect(response.status()).toBe(409);
});

test('update notes and delete', async ({ orders }) => {
  const { id } = await orders.createOk(newOrder());
  const withNotes = await (await orders.updateNotes(id, 'Fragile')).json();
  expect(withNotes.notes).toBe('Fragile');
  expect((await orders.remove(id)).status()).toBe(204);
});

test('create with invalid data', async ({ orders }) => {
  const response = await orders.create(newOrder({ zip: '123' }));
  expect(response.status()).toBe(400);
  expect((await response.json()).error).toBe('Zip code must have 5 digits');
});
