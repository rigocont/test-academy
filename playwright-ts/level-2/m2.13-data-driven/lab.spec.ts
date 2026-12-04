import { readFileSync } from 'node:fs';
import { join } from 'node:path';
import { test, expect } from '../framework/fixtures';
import { newOrder } from '../framework/data/generators';
import type { NewOrder } from '../framework/clients/types';
import { unsolved } from '../framework/support';

// M2.13 Data-driven tests
// A single test written once, which runs with lots of data.
// In Playwright you do it with a loop that creates one test() per case.
//   npx playwright test m2.13
//   npx playwright test m2.13 --list     (lists every generated case)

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

// ---------- 2. Boundary values for the quantity (between 1 and 10) ----------
// TODO: build the array with the boundary values and generate one test for each.
//       It must include 0, 1, 10 and 11, and a decimal (2.5).

// ---------- 3. Equivalence partitions for the customer name (2 to 50 characters) ----------
// TODO: one test per partition: empty, 1 character, 2, 50, 51 and only spaces.

// ---------- 4. Cases from a file ----------
// The expected prices live in framework/data/products.csv.
// TODO: read the CSV (you can reuse your readCsv from M2.7) and generate one test per product that
//       checks through the API that GET /api/products/:id returns that name and price.
const CSV = readFileSync(join(import.meta.dirname, '..', 'framework', 'data', 'products.csv'), 'utf-8');
void CSV;

test('TODO: quantity, customer and CSV cases', () => {
  unsolved('write sections 2, 3 and 4 and delete this test');
});

// Helper type for your cases
export type Case = { title: string; order: Partial<NewOrder>; status: number; error?: string };
