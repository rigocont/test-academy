import { readFileSync } from 'node:fs';
import { join } from 'node:path';
import { test, expect } from '../framework/fixtures';
import { newOrder } from '../framework/data/generators';
import type { NewOrder } from '../framework/clients/types';

// ---------- 1. Example: cases in an array ----------
const zipCases = [
  { zip: '0660', valid: false, reason: '4 digits' },
  { zip: '06600', valid: true, reason: '5 digits' },
  { zip: '066000', valid: false, reason: '6 digits' },
  { zip: '0660A', valid: false, reason: 'with a letter' },
];

for (const { zip, valid, reason } of zipCases) {
  test(`zip code ${reason} (${zip}) → ${valid ? 'accepts' : 'rejects'}`, async ({ orders }) => {
    const response = await orders.create(newOrder({ zip }));
    expect(response.status()).toBe(valid ? 201 : 400);
  });
}

export type Case = { title: string; order: Partial<NewOrder>; status: number; error?: string };

// ---------- 2. Boundary values for the quantity ----------
const QUANTITY_ERROR = 'Quantity must be an integer between 1 and 10';
const quantityCases: Case[] = [0, 1, 10, 11, 2.5].map((quantity) => {
  const valid = Number.isInteger(quantity) && quantity >= 1 && quantity <= 10;
  return {
    title: `quantity ${quantity}`,
    order: { products: [{ id: 1, quantity }] },
    status: valid ? 201 : 400,
    error: valid ? undefined : QUANTITY_ERROR,
  };
});

// ---------- 3. Customer name partitions ----------
const CUSTOMER_ERROR = 'Customer must be between 2 and 50 characters';
const customerCases: Case[] = [
  { title: 'empty customer', order: { customer: '' }, status: 400, error: CUSTOMER_ERROR },
  { title: '1-character customer', order: { customer: 'A' }, status: 400, error: CUSTOMER_ERROR },
  { title: '2-character customer', order: { customer: 'Al' }, status: 201 },
  { title: '50-character customer', order: { customer: 'A'.repeat(50) }, status: 201 },
  { title: '51-character customer', order: { customer: 'A'.repeat(51) }, status: 400, error: CUSTOMER_ERROR },
  { title: 'customer with only spaces', order: { customer: '     ' }, status: 400, error: CUSTOMER_ERROR },
];

for (const c of [...quantityCases, ...customerCases]) {
  test(`${c.title} → ${c.status}`, async ({ orders }) => {
    const response = await orders.create(newOrder(c.order));
    expect(response.status()).toBe(c.status);
    if (c.error) expect((await response.json()).error).toBe(c.error);
  });
}

// ---------- 4. Cases from a file ----------
const CSV = readFileSync(join(import.meta.dirname, '..', 'framework', 'data', 'products.csv'), 'utf-8');
const products = CSV.trim()
  .split('\n')
  .slice(1)
  .map((line) => {
    const [id, name, price] = line.split(',');
    return { id: Number(id), name, price: Number(price) };
  });

test.describe('prices according to products.csv', () => {
  for (const product of products) {
    test(`${product.name} costs ${product.price}`, async ({ request }) => {
      const response = await request.get(`/api/products/${product.id}`, { params: { delay: 0 } });
      expect(await response.json()).toMatchObject({ name: product.name, price: product.price });
    });
  }
});
