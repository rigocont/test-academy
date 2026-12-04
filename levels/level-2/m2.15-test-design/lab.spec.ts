import { test, expect } from '../framework/fixtures';
import { newOrder } from '../framework/data/generators';
import type { Status } from '../framework/clients/types';
import { unsolved } from '../framework/support';

// M2.15 Applied test design: state transitions and decision tables.
//
// User story: "As the shipping manager I want to change the status of an order
// so that the customer knows where it is."
//
// Acceptance criteria:
//   1. A new order is "pending".
//   2. pending → paid or cancelled.   paid → shipped or cancelled.   shipped → delivered.
//   3. delivered and cancelled are final statuses: they do not change.
//   4. Any other transition answers 409 with "Transition not allowed: <from> → <to>".
//   5. Only pending or cancelled orders can be deleted (409 otherwise).
//
// Before you code, draw the state diagram in guide.md and fill in the transition table.
//   npx playwright test m2.15

/** Takes a new order to `status` along the shortest valid path. Already complete. */
const PATH: Record<Status, Status[]> = {
  pending: [],
  paid: ['paid'],
  shipped: ['paid', 'shipped'],
  delivered: ['paid', 'shipped', 'delivered'],
  cancelled: ['cancelled'],
};

test('example: a new order is pending', async ({ orders }) => {
  const order = await orders.createOk(newOrder());
  expect(order.status).toBe('pending');
});

test('valid transitions (criterion 2)', async ({ orders }) => {
  unsolved('generate one test per valid transition, using PATH to prepare the starting status');
});

test('invalid transitions (criteria 3 and 4)', async ({ orders }) => {
  unsolved('generate one test per (from, to) pair that is NOT valid, including itself, and check 409 and the message');
});

test('deletion rules (criterion 5)', async ({ orders }) => {
  unsolved('decision table: one test per status, 204 if it is pending or cancelled and 409 otherwise');
});

void PATH;
