import { readFileSync } from 'node:fs';
import { join } from 'node:path';
import { test, expect } from '@playwright/test';
import { groupByCategory, uniqueCategories, priceDifferences, duplicateIds, readCsv } from './exercise';

const CSV = readFileSync(join(import.meta.dirname, '..', 'framework', 'data', 'products.csv'), 'utf-8');

test('readCsv converts the products file', () => {
  const products = readCsv(CSV);
  expect(products).toHaveLength(6);
  expect(products[3]).toEqual({ id: 4, name: 'Thermal mug', price: 249, category: 'home' });
});

test('readCsv ignores empty lines and spaces', () => {
  const text = 'id, name ,price,category\n\n 7 , Pen , 15 , stationery \n\n';
  expect(readCsv(text)).toEqual([{ id: 7, name: 'Pen', price: 15, category: 'stationery' }]);
});

test('groupByCategory uses a Map', () => {
  const groups = groupByCategory(readCsv(CSV));
  expect(groups).toBeInstanceOf(Map);
  expect(groups.get('home')?.map((p) => p.name)).toEqual(['Desk lamp', 'Thermal mug']);
  expect(groups.size).toBe(4);
});

test('uniqueCategories does not repeat', () => {
  expect(uniqueCategories(readCsv(CSV))).toEqual(['accessories', 'home', 'electronics', 'stationery']);
});

test('duplicateIds finds repeated ones', () => {
  expect(duplicateIds([3, 1, 3, 2, 1, 3])).toEqual([1, 3]);
  expect(duplicateIds([1, 2, 3])).toEqual([]);
});

test('priceDifferences compares expected against received', () => {
  const expected = readCsv(CSV);
  const received = expected.filter((p) => p.id !== 1).map((p) => (p.id === 4 ? { ...p, price: 259 } : p));
  expect(priceDifferences(expected, received)).toEqual([
    'Travel backpack: not found',
    'Thermal mug: expected 249, received 259',
  ]);
});
