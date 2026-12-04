import { expect, type Locator } from '@playwright/test';
import { BasePage } from './BasePage';

export class ProductsPage extends BasePage {
  readonly path = '/products.html';

  get cards(): Locator {
    return this.page.getByRole('article');
  }

  card(name: string): Locator {
    return this.cards.filter({ has: this.page.getByRole('heading', { name, exact: true }) });
  }

  async waitForLoad(): Promise<void> {
    await expect(this.page.getByText('Loading products...')).toBeHidden();
  }

  async add(...names: string[]): Promise<void> {
    for (const name of names) {
      // No button name: after the first click it says "Added".
      await this.card(name).getByRole('button').click();
    }
  }

  async search(text: string): Promise<void> {
    await this.page.getByLabel('Search products').fill(text);
  }

  async filterByCategory(label: string): Promise<void> {
    await this.page.getByLabel('Category').selectOption({ label });
  }
}
