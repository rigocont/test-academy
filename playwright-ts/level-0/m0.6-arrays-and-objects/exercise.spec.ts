import { test, expect } from '@playwright/test';
import { products, names, upToPrice, findById, categoryNames, createUser } from './exercise';

test('names returns one name per product', () => {
  const result = names(products);
  expect(result).toHaveLength(6);
  expect(result[0]).toBe('Travel backpack');
});

test('upToPrice filters by maximum price (boundary included)', () => {
  const cheap = upToPrice(products, 459);
  expect(cheap.map((p) => p.id)).toEqual([2, 4, 6]);
});

test('findById finds and also returns undefined', () => {
  expect(findById(products, 3)?.name).toBe('Wireless headphones');
  expect(findById(products, 99)).toBeUndefined();
});

test('categoryNames filters and sorts', () => {
  expect(categoryNames(products, 'home')).toEqual(['Desk lamp', 'Thermal mug']);
  expect(categoryNames(products, 'toys')).toEqual([]);
});

test('createUser builds the email and uses the default role', () => {
  expect(createUser('Ana')).toEqual({ name: 'Ana', email: 'ana@example.com', role: 'qa' });
  expect(createUser('Luis', 'admin').role).toBe('admin');
});
