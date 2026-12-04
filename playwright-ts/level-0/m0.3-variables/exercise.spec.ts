import { test, expect } from '@playwright/test';
import * as e from './exercise';

test('testUser is "standard"', () => {
  expect(e.testUser).toBe('standard');
});

test('port is 3000', () => {
  expect(e.port).toBe(3000);
});

test('headlessMode is true', () => {
  expect(e.headlessMode).toBe(true);
});

test('baseUrl uses the port', () => {
  expect(e.baseUrl).toBe('http://localhost:3000');
});

test('timeoutMs is 30 seconds in milliseconds', () => {
  expect(e.timeoutMs).toBe(30_000);
});

test('message combines user and URL', () => {
  expect(e.message).toBe('Testing as standard on http://localhost:3000');
});
