import { test, expect } from '../framework/fixtures';

// M2.3 Fixtures
// The same tests as M2.2, but now they ask for the Page Objects as fixtures.
// Compare: no `new`, no beforeEach and no login in every test.
// Your job: complete productsPage, cartPage and checkoutPage in framework/fixtures.ts.
//   npx playwright test m2.3

test('the cart adds up quantities and total', async ({ productsPage, cartPage }) => {
  await productsPage.add('Thermal mug', 'Thermal mug', 'Notebook');
  await productsPage.header.goToCart();
  await expect(cartPage.rows).toHaveCount(2);
  await expect(cartPage.total).toHaveText('$597 MXN');
});

test('full checkout', async ({ productsPage, cartPage, checkoutPage }) => {
  await productsPage.add('Travel backpack');
  await productsPage.header.goToCart();
  await cartPage.checkout();
  await checkoutPage.placeOrder({ firstName: 'Ana', lastName: 'López', zip: '06600' });
  await expect(checkoutPage.confirmation).toBeVisible();
});

test('the products page arrives already loaded', async ({ productsPage }) => {
  // No waitForLoad() here: the fixture already did it.
  await expect(productsPage.cards).toHaveCount(6);
});

test.describe('with another user', () => {
  // Fixture options are changed per group with test.use().
  test.use({ user: 'admin' });

  test('admin can also buy', async ({ productsPage }) => {
    await expect(productsPage.header.currentUser).toHaveText('admin');
  });
});

test('login is still available as a fixture', async ({ loginPage }) => {
  await loginPage.logIn('nobody', 'x');
  await expect(loginPage.errorMessage).toHaveText('Invalid username or password');
});
