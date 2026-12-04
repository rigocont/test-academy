import { test, expect } from '@playwright/test';

// M2.8 Reading and refactoring someone else's code
// These tests PASS, but a team inherited them and nobody wants to maintain them.
// Your task: refactor them using the framework (fixtures and Page Objects) WITHOUT changing
// what they check. When you finish they must still pass.
//
// Before touching anything, write the list of "code smells" you find in your PR.
// Hints: names, duplication, magic data, fragile locators, fixed waits,
// tests that check many things, assertions that do not wait.
//   npx playwright test m2.8

test('test1', async ({ page }) => {
  await page.goto('http://localhost:' + (process.env.PORT ?? 3000) + '/');
  await page.locator('input[name=username]').fill('standard');
  await page.locator('input[name=password]').fill('secret123');
  await page.locator('button[type=submit]').click();
  await page.waitForTimeout(1000);
  await page.locator('ul li:nth-child(4) button').click();
  await page.locator('ul li:nth-child(4) button').click();
  await page.locator('ul li:nth-child(6) button').click();
  expect(await page.locator('.counter').textContent()).toBe('3');
  await page.locator('header a:nth-child(5)').click();
  await page.waitForTimeout(500);
  expect(await page.locator('tbody tr').count()).toBe(2);
  expect(await page.locator('[data-testid=total]').textContent()).toBe('$597 MXN');
  await page.locator('#checkout-link').click();
  await page.locator('input[name=firstName]').fill('Ana');
  await page.locator('input[name=lastName]').fill('López');
  await page.locator('input[name=zip]').fill('123');
  await page.locator('button[type=submit]').click();
  expect(await page.locator('#error').textContent()).toBe('Zip code must have 5 digits');
  await page.locator('input[name=zip]').fill('06600');
  await page.locator('button[type=submit]').click();
  await page.waitForTimeout(500);
  expect(await page.locator('#confirmation').isVisible()).toBe(true);
});

test('test2', async ({ page }) => {
  await page.goto('http://localhost:' + (process.env.PORT ?? 3000) + '/');
  await page.locator('input[name=username]').fill('standard');
  await page.locator('input[name=password]').fill('secret123');
  await page.locator('button[type=submit]').click();
  await page.waitForTimeout(1000);
  await page.locator('#category').selectOption('electronics');
  expect(await page.locator('article').count()).toBe(2);
  await page.locator('#search').fill('xyz');
  expect(await page.locator('#no-results').isVisible()).toBe(true);
});
