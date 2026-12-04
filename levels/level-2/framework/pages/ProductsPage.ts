import { expect, type Locator } from '@playwright/test';
import { BasePage } from './BasePage';
import { unsolved } from '../support';

// M2.2: complete this Page Object.

export class ProductsPage extends BasePage {
  readonly path = '/products.html';

  /** Every visible product card (each one is an <article>). */
  get cards(): Locator {
    return unsolved('ProductsPage.cards');
  }

  /** The card of the product with that exact name. */
  card(name: string): Locator {
    return unsolved('ProductsPage.card');
  }

  /** Waits for "Loading products..." to finish. */
  async waitForLoad(): Promise<void> {
    unsolved('ProductsPage.waitForLoad');
  }

  /** Adds one or more products. If a name is repeated, it is added twice. */
  async add(...names: string[]): Promise<void> {
    unsolved('ProductsPage.add');
  }

  async search(text: string): Promise<void> {
    unsolved('ProductsPage.search');
  }

  /** Receives the visible label: "Electronics", "Home"... */
  async filterByCategory(label: string): Promise<void> {
    unsolved('ProductsPage.filterByCategory');
  }
}
