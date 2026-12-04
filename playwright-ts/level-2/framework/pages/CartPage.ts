import type { Locator } from '@playwright/test';
import { BasePage } from './BasePage';
import { unsolved } from '../support';

// M2.2: complete this Page Object.

export class CartPage extends BasePage {
  readonly path = '/cart.html';

  /** The rows of the table body (without the header). */
  get rows(): Locator {
    return unsolved('CartPage.rows');
  }

  /** The row of the product with that name. */
  row(name: string): Locator {
    return unsolved('CartPage.row');
  }

  get total(): Locator {
    return unsolved('CartPage.total');
  }

  get emptyMessage(): Locator {
    return unsolved('CartPage.emptyMessage');
  }

  async remove(name: string): Promise<void> {
    unsolved('CartPage.remove');
  }

  async checkout(): Promise<void> {
    unsolved('CartPage.checkout');
  }
}
