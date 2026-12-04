import { test, expect } from '../framework/fixtures';
import { OrdersPage } from '../framework/pages/OrdersPage';
import { getToken } from '../framework/clients/ApiClient';
import { uniqueCustomer, newOrder } from '../framework/data/generators';
import type { Order } from '../framework/clients/types';

// M2.4 Advanced locators and strategy
// These tests ARE ALREADY WRITTEN. Complete framework/pages/OrdersPage.ts.
// Each test creates its own orders through the API with a unique customer: that way it never depends
// on another test's data or on the order of the table.
//   npx playwright test m2.4

async function createOrders(request: import('@playwright/test').APIRequestContext, customer: string, count: number) {
  const token = await getToken(request);
  const created: Order[] = [];
  for (let i = 0; i < count; i++) {
    const response = await request.post('/api/orders', {
      headers: { Authorization: `Bearer ${token}` },
      data: newOrder({ customer }),
    });
    created.push(await response.json());
  }
  return created;
}

test.beforeEach(async ({ productsPage }) => {
  // Logs in through the UI (M2.3 fixture) and goes to Orders.
  await productsPage.header.goTo('Orders');
});

test('searching for a customer leaves only their orders', async ({ page, request }) => {
  const customer = uniqueCustomer('Search');
  await createOrders(request, customer, 2);
  const orders = new OrdersPage(page);
  await orders.searchCustomer(customer);
  await expect(orders.rows).toHaveCount(2);
});

test('orderRow does not confuse #1 with #12', async ({ page }) => {
  const orders = new OrdersPage(page);
  await expect(orders.orderRow(1)).toHaveCount(1);
  await expect(orders.orderRow(1)).not.toContainText('#12');
});

test('cell finds the column by its header', async ({ page, request }) => {
  const customer = uniqueCustomer('Cell');
  const [order] = await createOrders(request, customer, 1);
  const orders = new OrdersPage(page);
  await orders.searchCustomer(customer);
  const row = orders.orderRow(order.id);
  await expect(await orders.cell(row, 'Customer')).toHaveText(customer);
  await expect(await orders.cell(row, 'Status')).toHaveText('pending');
  await expect(await orders.cell(row, 'Total')).toHaveText('$498 MXN');
});

test('filter by status', async ({ page }) => {
  const orders = new OrdersPage(page);
  await orders.filterByStatus('Delivered');
  await expect(orders.rows.first()).toBeVisible();
  for (const row of await orders.rows.all()) {
    await expect(await orders.cell(row, 'Status')).toHaveText('delivered');
  }
});

test('pagination', async ({ page, request }) => {
  const customer = uniqueCustomer('Pages');
  await createOrders(request, customer, 7); // 5 per page → 2 pages
  const orders = new OrdersPage(page);
  await orders.searchCustomer(customer);
  await expect(orders.currentPage).toHaveText('Page 1 of 2');
  await expect(orders.rows).toHaveCount(5);
  await orders.nextPage();
  await expect(orders.currentPage).toHaveText('Page 2 of 2');
  await expect(orders.rows).toHaveCount(2);
});

test('the details open in a dialog and allow paying', async ({ page, request }) => {
  const customer = uniqueCustomer('Details');
  const [order] = await createOrders(request, customer, 1);
  const orders = new OrdersPage(page);
  await orders.searchCustomer(customer);

  const details = await orders.viewDetails(order.id);
  await expect(details).toBeVisible();
  await expect(details.getByRole('heading')).toHaveText(`Order #${order.id}`);
  await expect(details.getByTestId('detail-customer')).toHaveText(customer);

  await details.getByRole('button', { name: 'Mark as paid' }).click();
  await expect(details.getByTestId('detail-status')).toHaveText('paid');

  // Paying twice is not allowed: the dialog shows the API error.
  await details.getByRole('button', { name: 'Mark as paid' }).click();
  await expect(details.getByRole('alert')).toHaveText('Transition not allowed: paid → paid');

  await details.getByRole('button', { name: 'Close' }).click();
  await expect(details).toBeHidden();
  await expect(await orders.cell(orders.orderRow(order.id), 'Status')).toHaveText('paid');
});
