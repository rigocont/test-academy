import type { Locator } from '@playwright/test';
import { BasePage } from './BasePage';
import { unsolved } from '../support';

// M2.2: complete this Page Object.

export interface ShippingData {
  firstName?: string;
  lastName?: string;
  zip?: string;
}

export class CheckoutPage extends BasePage {
  readonly path = '/checkout.html';

  get error(): Locator {
    return unsolved('CheckoutPage.error');
  }

  /** The heading "Thank you for your purchase!". */
  get confirmation(): Locator {
    return unsolved('CheckoutPage.confirmation');
  }

  get orderNumber(): Locator {
    return unsolved('CheckoutPage.orderNumber');
  }

  /** Fills in only the fields present in `data` and clicks "Place order". */
  async placeOrder(data: ShippingData): Promise<void> {
    unsolved('CheckoutPage.placeOrder');
  }
}
