import type { Locator } from '@playwright/test';
import { BasePage } from './BasePage';

export interface ShippingData {
  firstName?: string;
  lastName?: string;
  zip?: string;
}

export class CheckoutPage extends BasePage {
  readonly path = '/checkout.html';

  get error(): Locator {
    return this.page.getByRole('alert');
  }

  get confirmation(): Locator {
    return this.page.getByRole('heading', { name: 'Thank you for your purchase!' });
  }

  get orderNumber(): Locator {
    return this.page.getByTestId('order-number');
  }

  async placeOrder(data: ShippingData): Promise<void> {
    if (data.firstName !== undefined) await this.page.getByLabel('First name').fill(data.firstName);
    if (data.lastName !== undefined) await this.page.getByLabel('Last name').fill(data.lastName);
    if (data.zip !== undefined) await this.page.getByLabel('Zip code').fill(data.zip);
    await this.page.getByRole('button', { name: 'Place order' }).click();
  }
}
