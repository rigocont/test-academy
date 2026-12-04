import { test, expect } from '../framework/fixtures';
import { uniqueCustomer, newOrder } from '../framework/data/generators';

// M2.14 UI + API together
// These tests ARE ALREADY WRITTEN. Complete the `ordersPage` fixture in framework/fixtures.ts:
// it must sign in WITHOUT going through the login screen, storing username and token
// in localStorage with page.addInitScript(), and then open the orders page.
//
// The idea: prepare data through the API (fast and stable) and check through the UI only what matters.
// Compare the time of these tests with the M2.4 tests, which sign in through the UI.
//   npx playwright test m2.14

test('an order created through the API shows up in the table', async ({ orders, ordersPage }) => {
  const customer = uniqueCustomer('Api');
  const order = await orders.createOk(newOrder({ customer }));
  await ordersPage.searchCustomer(customer);
  const row = ordersPage.orderRow(order.id);
  await expect(await ordersPage.cell(row, 'Status')).toHaveText('pending');
});

test('a status change through the API shows in the details', async ({ orders, ordersPage }) => {
  const customer = uniqueCustomer('Status');
  const order = await orders.createOk(newOrder({ customer }));
  await orders.changeStatusOk(order.id, 'paid');
  await orders.changeStatusOk(order.id, 'shipped');
  await ordersPage.searchCustomer(customer);
  const details = await ordersPage.viewDetails(order.id);
  await expect(details.getByTestId('detail-status')).toHaveText('shipped');
});

test('paying through the UI is reflected in the API', async ({ orders, ordersPage }) => {
  const customer = uniqueCustomer('Ui');
  const order = await orders.createOk(newOrder({ customer }));
  await ordersPage.searchCustomer(customer);
  const details = await ordersPage.viewDetails(order.id);
  await details.getByRole('button', { name: 'Mark as paid' }).click();
  await expect(details.getByTestId('detail-status')).toHaveText('paid');

  // The source of truth is the API.
  const updated = await (await orders.getOne(order.id)).json();
  expect(updated.status).toBe('paid');
});

test('notes saved through the API show in the details', async ({ orders, ordersPage }) => {
  const customer = uniqueCustomer('Notes');
  const order = await orders.createOk(newOrder({ customer }));
  await orders.updateNotes(order.id, 'Ring the bell twice');
  await ordersPage.searchCustomer(customer);
  const details = await ordersPage.viewDetails(order.id);
  await expect(details.getByTestId('detail-notes')).toHaveText('Ring the bell twice');
});

test('with an expired token the page goes back to the login', async ({ page }) => {
  await page.addInitScript(() => {
    localStorage.setItem('username', 'standard');
    localStorage.setItem('token', 'tk-expired');
  });
  await page.goto('/orders.html');
  await expect(page.getByRole('heading', { name: 'Sign in' })).toBeVisible();
});
