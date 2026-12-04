import { test, expect } from '@playwright/test';
import { STANDARD_STATE } from '../paths';
import { unsolved } from '../../level-2/framework/support';

// M3.2 Reusable session with storageState.
// The "level-3-setup" project (auth.setup.ts) already logged in and saved the state in STANDARD_STATE.
// Use it so these tests start with a session, without going through the login.
//   npx playwright test m3.2

// TODO: apply the saved state to every test in this file with test.use({ storageState: ... })

test('starts with the session open', async ({ page }) => {
  unsolved('go straight to /products.html and check that the current user is "standard"');
});

test('the session includes the API token', async ({ page }) => {
  unsolved('go to /orders.html and check that the orders table is shown (the page needs the token)');
});

test.describe('without a session', () => {
  // TODO: this group must start WITHOUT a session even though the file uses storageState.
  //       Hint: test.use({ storageState: { cookies: [], origins: [] } })

  test('products without a session goes back to the login', async ({ page }) => {
    unsolved('go to /products.html and check that you end up on the login');
  });
});
