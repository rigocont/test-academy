import type { Locator } from '@playwright/test';
import { BasePage } from './BasePage';

export class CartPage extends BasePage {
  readonly path = '/cart.html';

  get rows(): Locator {
    return this.page.getByRole('table', { name: 'Products in the cart' }).locator('tbody tr');
  }

  row(name: string): Locator {
    return this.rows.filter({ has: this.page.getByRole('cell', { name, exact: true }) });
  }

  get total(): Locator {
    return this.page.getByTestId('total');
  }

  get emptyMessage(): Locator {
    return this.page.getByText('Your cart is empty');
  }

  async remove(name: string): Promise<void> {
    await this.row(name).getByRole('button', { name: 'Remove' }).click();
  }

  async checkout(): Promise<void> {
    await this.page.getByRole('link', { name: 'Checkout' }).click();
  }
}
