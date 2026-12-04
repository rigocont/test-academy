import { test, expect } from '@playwright/test';
import { logIn, unsolved } from '../support';

// M1.5 Waits
// Playwright waits by itself (auto-waiting) before each action and in each web-first assertion.
// Course rule: never use page.waitForTimeout() in a test you hand in.
//   npx playwright test m1.5 --repeat-each=5     (repeats each test to find the unstable ones)

test('the products load after a slow API call', async ({ page }) => {
  await logIn(page);
  unsolved('check that "Loading products..." disappears and that 6 items appear, without fixed waits');
});

test('the "slow" user takes a while to log in', async ({ page }) => {
  // The "slow" user takes 1.5 s to redirect.
  unsolved('log in by hand with "slow" and check that you end up on the products page');
});

test('FLAKY TEST: the sales report', async ({ page }) => {
  await logIn(page);
  await page.getByRole('link', { name: 'Reports' }).click();
  await page.getByRole('button', { name: 'Generate sales report' }).click();

  // The report takes between 1 and 3 seconds. This fixed wait passes sometimes and fails others.
  await page.waitForTimeout(1500);
  expect(await page.getByRole('status').textContent()).toBe('Report ready');

  unsolved('replace the two lines above with a web-first assertion and run with --repeat-each=5');
});

test('wait for a network response', async ({ page }) => {
  await logIn(page);
  // Sometimes you want to check the API call the page makes.
  unsolved('reload the page waiting for the /api/products response with page.waitForResponse and check that its status is 200');
});
