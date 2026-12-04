import type { Locator } from '@playwright/test';
import { BasePage } from './BasePage';
import { unsolved } from '../support';

// M2.4: complete this Page Object. You practice locators on dynamic tables and dialogs.

export type Column = 'Order' | 'Customer' | 'Status' | 'Total';

export class OrdersPage extends BasePage {
  readonly path = '/orders.html';

  get table(): Locator {
    return unsolved('OrdersPage.table');
  }

  /** Rows of the table body. */
  get rows(): Locator {
    return unsolved('OrdersPage.rows');
  }

  /** The row whose "Order" cell is exactly "#<id>". Careful: "#1" must not match "#12". */
  orderRow(id: number): Locator {
    return unsolved('OrdersPage.orderRow');
  }

  /**
   * The cell of a column within a row.
   * Do not hard-code the column position: work it out by reading the table headers,
   * so the test keeps working if someone changes the column order.
   */
  async cell(row: Locator, column: Column): Promise<Locator> {
    return unsolved('OrdersPage.cell');
  }

  async searchCustomer(text: string): Promise<void> {
    unsolved('OrdersPage.searchCustomer');
  }

  /** Receives the visible label: "Pending", "Paid"... */
  async filterByStatus(label: string): Promise<void> {
    unsolved('OrdersPage.filterByStatus');
  }

  /** The text "Page X of Y". */
  get currentPage(): Locator {
    return unsolved('OrdersPage.currentPage');
  }

  async nextPage(): Promise<void> {
    unsolved('OrdersPage.nextPage');
  }

  /** The details dialog (role="dialog"). */
  get details(): Locator {
    return unsolved('OrdersPage.details');
  }

  /** Clicks "View details" for that order and returns the dialog. */
  async viewDetails(id: number): Promise<Locator> {
    return unsolved('OrdersPage.viewDetails');
  }
}
