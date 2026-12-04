import type { NewOrder } from '../clients/types';

// Test data generators. Already complete.
//
// Level 2 rule: tests that run in parallel against the same server
// NEVER modify data that other tests use. Each test creates its own with a
// unique name and searches only by that name.

let counter = 0;

/** A customer name that is never repeated across tests or runs. */
export function uniqueCustomer(prefix = 'QA Customer'): string {
  counter++;
  const suffix = `${Date.now().toString(36)}${process.pid.toString(36)}${counter}`;
  return `${prefix} ${suffix}`.slice(0, 50);
}

/** A valid order. Change only what you need with `changes`. */
export function newOrder(changes: Partial<NewOrder> = {}): NewOrder {
  return {
    customer: uniqueCustomer(),
    zip: '06600',
    products: [{ id: 4, quantity: 2 }], // 2 thermal mugs = $498
    ...changes,
  };
}
