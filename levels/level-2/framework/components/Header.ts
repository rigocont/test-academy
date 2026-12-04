import type { Locator, Page } from '@playwright/test';

export type Section = 'Products' | 'Orders' | 'Reports' | 'Tools';

/**
 * Reusable component: the header appears on every page with a session.
 * This file is already complete. Use it as an example of how a Page Object is written.
 */
export class Header {
  readonly root: Locator;
  readonly cartCount: Locator;
  readonly currentUser: Locator;

  constructor(private readonly page: Page) {
    this.root = page.getByRole('navigation', { name: 'Main' });
    this.cartCount = page.getByTestId('cart-count');
    this.currentUser = page.getByTestId('current-user');
  }

  async goTo(section: Section) {
    await this.root.getByRole('link', { name: section, exact: true }).click();
  }

  async goToCart() {
    await this.root.getByRole('link', { name: /Cart/ }).click();
  }

  async logOut() {
    await this.root.getByRole('button', { name: 'Log out' }).click();
  }
}
