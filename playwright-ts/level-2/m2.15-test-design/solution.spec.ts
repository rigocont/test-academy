import { test, expect } from '../framework/fixtures';
import { newOrder } from '../framework/data/generators';
import type { Status } from '../framework/clients/types';
import type { OrdersClient } from '../framework/clients/OrdersClient';

const STATUSES: Status[] = ['pending', 'paid', 'shipped', 'delivered', 'cancelled'];

const VALID: Record<Status, Status[]> = {
  pending: ['paid', 'cancelled'],
  paid: ['shipped', 'cancelled'],
  shipped: ['delivered'],
  delivered: [],
  cancelled: [],
};

const PATH: Record<Status, Status[]> = {
  pending: [],
  paid: ['paid'],
  shipped: ['paid', 'shipped'],
  delivered: ['paid', 'shipped', 'delivered'],
  cancelled: ['cancelled'],
};

async function orderAt(orders: OrdersClient, status: Status) {
  const order = await orders.createOk(newOrder());
  for (const step of PATH[status]) await orders.changeStatusOk(order.id, step);
  return order.id;
}

test('example: a new order is pending', async ({ orders }) => {
  const order = await orders.createOk(newOrder());
  expect(order.status).toBe('pending');
});

test.describe('valid transitions', () => {
  for (const from of STATUSES) {
    for (const to of VALID[from]) {
      test(`${from} → ${to}`, async ({ orders }) => {
        const id = await orderAt(orders, from);
        const updated = await orders.changeStatusOk(id, to);
        expect(updated.status).toBe(to);
      });
    }
  }
});

test.describe('invalid transitions', () => {
  for (const from of STATUSES) {
    for (const to of STATUSES.filter((s) => !VALID[from].includes(s))) {
      test(`${from} → ${to} is 409`, async ({ orders }) => {
        const id = await orderAt(orders, from);
        const response = await orders.changeStatus(id, to);
        expect(response.status()).toBe(409);
        expect((await response.json()).error).toBe(`Transition not allowed: ${from} → ${to}`);
      });
    }
  }
});

test.describe('deletion rules', () => {
  for (const status of STATUSES) {
    const allowed = status === 'pending' || status === 'cancelled';
    test(`deleting a ${status} order → ${allowed ? 204 : 409}`, async ({ orders }) => {
      const id = await orderAt(orders, status);
      expect((await orders.remove(id)).status()).toBe(allowed ? 204 : 409);
    });
  }
});
