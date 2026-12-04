import { test, expect } from '@playwright/test';
import { classifyStatus, isValidAge, countPassed, browserName, generateCases } from './exercise';

test.describe('classifyStatus', () => {
  const cases: [number, string][] = [
    [200, 'success'],
    [204, 'success'],
    [301, 'redirect'],
    [404, 'client-error'],
    [500, 'server-error'],
    [100, 'unknown'],
  ];
  for (const [code, expected] of cases) {
    test(`${code} is ${expected}`, () => {
      expect(classifyStatus(code)).toBe(expected);
    });
  }
});

test.describe('isValidAge (boundary values)', () => {
  test('17 is not valid', () => expect(isValidAge(17)).toBe(false));
  test('18 is valid', () => expect(isValidAge(18)).toBe(true));
  test('99 is valid', () => expect(isValidAge(99)).toBe(true));
  test('100 is not valid', () => expect(isValidAge(100)).toBe(false));
});

test('countPassed counts only "passed"', () => {
  expect(countPassed(['passed', 'failed', 'passed', 'skipped'])).toBe(2);
  expect(countPassed([])).toBe(0);
});

test('browserName translates the projects', () => {
  expect(browserName('chromium')).toBe('Chrome');
  expect(browserName('firefox')).toBe('Firefox');
  expect(browserName('webkit')).toBe('Safari');
  expect(browserName('ie')).toBe('Not supported');
});

test('generateCases creates N names', () => {
  expect(generateCases(3)).toEqual(['Case 1', 'Case 2', 'Case 3']);
  expect(generateCases(0)).toEqual([]);
});
