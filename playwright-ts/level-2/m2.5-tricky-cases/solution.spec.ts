import { readFile } from 'node:fs/promises';
import { join } from 'node:path';
import { test, expect } from '../framework/fixtures';

const CSV = join(import.meta.dirname, '..', 'framework', 'data', 'products.csv');

test.beforeEach(async ({ productsPage }) => {
  await productsPage.header.goTo('Tools');
});

const result = (page: import('@playwright/test').Page) =>
  page.getByRole('region', { name: 'Browser dialogs' }).getByRole('status');

test('example: accept an alert', async ({ page }) => {
  page.once('dialog', async (dialog) => {
    expect(dialog.type()).toBe('alert');
    expect(dialog.message()).toBe('This is a test alert');
    await dialog.accept();
  });
  await page.getByRole('button', { name: 'Show alert' }).click();
  await expect(page.getByRole('status').first()).toHaveText('Alert closed');
});

test('confirm: accepting empties the cart', async ({ page }) => {
  page.once('dialog', (dialog) => dialog.accept());
  await page.getByRole('button', { name: 'Empty cart' }).click();
  await expect(result(page)).toHaveText('Cart emptied');
});

test('confirm: cancelling keeps the cart', async ({ page }) => {
  page.once('dialog', (dialog) => dialog.dismiss());
  await page.getByRole('button', { name: 'Empty cart' }).click();
  await expect(result(page)).toHaveText('Cart kept');
});

test('prompt: type a value', async ({ page }) => {
  page.once('dialog', async (dialog) => {
    expect(dialog.type()).toBe('prompt');
    expect(dialog.defaultValue()).toBe('My list');
    await dialog.accept('Gifts');
  });
  await page.getByRole('button', { name: 'Rename list' }).click();
  await expect(result(page)).toHaveText('List renamed to "Gifts"');
});

test('new tab: the manual', async ({ page }) => {
  const popupPromise = page.waitForEvent('popup');
  await page.getByRole('link', { name: 'Open user manual' }).click();
  const manual = await popupPromise;
  await expect(manual).toHaveTitle('QA Store | User manual');
  await expect(manual.getByText('Manual version: 2.1')).toBeVisible();
});

test('iframe: send a question to support', async ({ page }) => {
  const support = page.getByTitle('Support').contentFrame();
  await support.getByLabel('Your question').fill('Hello');
  await support.getByRole('button', { name: 'Send question' }).click();
  await expect(support.getByRole('status')).toContainText('We received your question: "Hello"');
});

test('upload a file', async ({ page }) => {
  await page.getByLabel('Upload products file').setInputFiles(CSV);
  await expect(page.getByText('products.csv: 6 products loaded')).toBeVisible();
});

test('download a file', async ({ page }) => {
  const downloadPromise = page.waitForEvent('download');
  await page.getByRole('button', { name: 'Download inventory' }).click();
  const download = await downloadPromise;
  expect(download.suggestedFilename()).toBe('inventory.csv');
  const content = await readFile(await download.path(), 'utf-8');
  expect(content.trim().split('\n')).toHaveLength(7);
  expect(content).toContain('4,Thermal mug,249,home');
});
