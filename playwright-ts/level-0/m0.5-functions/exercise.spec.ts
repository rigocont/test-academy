import { test, expect } from '@playwright/test';
import { isValidEmail, formatPrice, calculateTotal, testName, invalidEmails } from './exercise';

test.describe('isValidEmail', () => {
  test('accepts ana@example.com', () => expect(isValidEmail('ana@example.com')).toBe(true));
  test('rejects without @', () => expect(isValidEmail('anaexample.com')).toBe(false));
  test('rejects two @', () => expect(isValidEmail('ana@@example.com')).toBe(false));
  test('rejects a domain without a dot', () => expect(isValidEmail('ana@example')).toBe(false));
  test('rejects a domain ending in a dot', () => expect(isValidEmail('ana@example.')).toBe(false));
  test('rejects without a user', () => expect(isValidEmail('@example.com')).toBe(false));
});

test('formatPrice adds sign, commas and currency', () => {
  expect(formatPrice(1299)).toBe('$1,299 MXN');
  expect(formatPrice(99)).toBe('$99 MXN');
});

test('calculateTotal adds up and applies an optional discount', () => {
  expect(calculateTotal([100, 200])).toBe(300);
  expect(calculateTotal([100, 200], 10)).toBe(270);
  expect(calculateTotal([])).toBe(0);
});

test('testName builds the name with the module', () => {
  expect(testName('login', 'locked user')).toBe('[login] locked user');
});

test('invalidEmails returns only the ones that fail', () => {
  expect(invalidEmails(['ana@example.com', 'no-at-sign', 'luis@example'])).toEqual(['no-at-sign', 'luis@example']);
});
