import { test, expect } from '@playwright/test';
import { classifyFailure, groupFailures } from './exercise';

// Real (trimmed) messages from Playwright runs.
const MESSAGES = {
  network: 'page.goto: net::ERR_CONNECTION_REFUSED at http://localhost:3000/',
  network2: 'apiRequestContext.get: connect ECONNREFUSED 127.0.0.1:3000',
  server: 'expect(received).toBe(expected)\n\nExpected: 200\nReceived: 500',
  locator: "locator.click: Error: strict mode violation: getByRole('button') resolved to 3 elements",
  locator2: "expect(locator).toBeVisible() failed\n\nLocator: getByText('Hello')\nExpected: visible\nError: element(s) not found",
  timeout: 'Test timeout of 30000ms exceeded.',
  assertion: 'expect(received).toEqual(expected)\n\n- Expected  - 1\n+ Received  + 1',
  other: 'TypeError: Cannot read properties of undefined',
};

test('classifies each type', () => {
  expect(classifyFailure(MESSAGES.network)).toBe('network');
  expect(classifyFailure(MESSAGES.network2)).toBe('network');
  expect(classifyFailure(MESSAGES.server)).toBe('server');
  expect(classifyFailure(MESSAGES.locator)).toBe('locator');
  expect(classifyFailure(MESSAGES.timeout)).toBe('timeout');
  expect(classifyFailure(MESSAGES.assertion)).toBe('assertion');
  expect(classifyFailure(MESSAGES.other)).toBe('unknown');
});

test('respects the order of the rules', () => {
  // It contains "expect(" but the cause is that the element does not exist.
  expect(classifyFailure(MESSAGES.locator2)).toBe('locator');
  // A 404 is not a server failure.
  expect(classifyFailure('expect(received).toBe(expected)\nReceived: 404')).toBe('assertion');
});

test('groups and sorts by count', () => {
  expect(groupFailures([MESSAGES.timeout, MESSAGES.network, MESSAGES.assertion, MESSAGES.network2])).toEqual([
    { type: 'network', count: 2 },
    { type: 'assertion', count: 1 },
    { type: 'timeout', count: 1 },
  ]);
  expect(groupFailures([])).toEqual([]);
});
