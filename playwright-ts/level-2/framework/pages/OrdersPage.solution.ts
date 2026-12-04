import type { Locator } from '@playwright/test';
import { BasePage } from './BasePage';

export type Column = 'Order' | 'Customer' | 'Status' | 'Total';

export class OrdersPage extends BasePage {
  readonly path = '/orders.html';

  get table(): Locator {
    return this.page.getByRole('table', { name: 'Orders' });
  }

  get rows(): Locator {
    return this.table.locator('tbody tr');
  }

  orderRow(id: number): Locator {
    return this.rows.filter({ has: this.page.getByRole('cell', { name: `#${id}`, exact: true }) });
  }

  async cell(row: Locator, column: Column): Promise<Locator> {
    const headers = await this.table.getByRole('columnheader').allTextContents();
    const index = headers.indexOf(column);
    if (index === -1) throw new Error(`The table has no "${column}" column`);
    return row.getByRole('cell').nth(index);
  }

  async searchCustomer(text: string): Promise<void> {
    await this.page.getByLabel('Search customer').fill(text);
  }

  async filterByStatus(label: string): Promise<void> {
    await this.page.getByLabel('Status').selectOption({ label });
  }

  get currentPage(): Locator {
    return this.page.getByRole('navigation', { name: 'Pagination' }).getByText(/^Page \d+ of \d+$/);
  }

  async nextPage(): Promise<void> {
    await this.page.getByRole('button', { name: 'Next' }).click();
  }

  get details(): Locator {
    return this.page.getByRole('dialog');
  }

  async viewDetails(id: number): Promise<Locator> {
    await this.orderRow(id).getByRole('button', { name: 'View details' }).click();
    return this.details;
  }
}
