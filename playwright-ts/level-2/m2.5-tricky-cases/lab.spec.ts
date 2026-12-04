import { test, expect } from '../framework/fixtures';
import { unsolved } from '../framework/support';

// M2.5 Synchronization and tricky cases
// Browser dialogs, new tabs, iframes, uploading and downloading files.
// Everything is on the store's Tools page.
//   npx playwright test m2.5

test.beforeEach(async ({ productsPage }) => {
  await productsPage.header.goTo('Tools');
});

test('example: accept an alert', async ({ page }) => {
  // Playwright closes dialogs by itself (it dismisses them). To check or accept them,
  // register the handler BEFORE the action that opens the dialog.
  page.once('dialog', async (dialog) => {
    expect(dialog.type()).toBe('alert');
    expect(dialog.message()).toBe('This is a test alert');
    await dialog.accept();
  });
  await page.getByRole('button', { name: 'Show alert' }).click();
  await expect(page.getByRole('status').first()).toHaveText('Alert closed');
});

test('confirm: accepting empties the cart', async ({ page }) => {
  unsolved('accept the "Empty cart" confirm and check "Cart emptied"');
});

test('confirm: cancelling keeps the cart', async ({ page }) => {
  unsolved('dismiss the confirm and check "Cart kept"');
});

test('prompt: type a value', async ({ page }) => {
  unsolved('answer the "Rename list" prompt with "Gifts" and check "List renamed to \\"Gifts\\""');
});

test('new tab: the manual', async ({ page }) => {
  unsolved('wait for the "popup" event when clicking "Open user manual" and check the title and version 2.1');
});

test('iframe: send a question to support', async ({ page }) => {
  unsolved('use page.frameLocator or getByTitle("Support").contentFrame() to type and send the question "Hello"');
});

test('upload a file', async ({ page }) => {
  unsolved('upload framework/data/products.csv with setInputFiles and check "products.csv: 6 products loaded"');
});

test('download a file', async ({ page }) => {
  unsolved('wait for the "download" event, check the name inventory.csv and that its content has 7 lines');
});
