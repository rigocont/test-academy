import { test, expect } from '@playwright/test';
import { greetUser, fetchTwice, nameOrNothing, waitUntil } from './exercise';

test('greetUser waits for the API', async () => {
  expect(await greetUser(1)).toBe('Hello, Ana López');
});

test('fetchTwice returns two names', async () => {
  expect(await fetchTwice()).toEqual(['Ana López', 'Ana López']);
});

test('nameOrNothing handles the error', async () => {
  expect(await nameOrNothing(1)).toBe('Ana López');
  expect(await nameOrNothing(99)).toBe('No user');
});

test('waitUntil returns true when the condition is met in time', async () => {
  const readyAt = Date.now() + 300;
  expect(await waitUntil(() => Date.now() >= readyAt, 1000)).toBe(true);
});

test('waitUntil returns false when time runs out', async () => {
  const start = Date.now();
  expect(await waitUntil(() => false, 300)).toBe(false);
  expect(Date.now() - start).toBeGreaterThanOrEqual(250);
});
