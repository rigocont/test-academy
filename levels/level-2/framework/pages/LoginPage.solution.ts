import { expect, type Locator } from '@playwright/test';
import { BasePage } from './BasePage';
import { PASSWORD } from '../support';

export class LoginPage extends BasePage {
  readonly path = '/';

  get errorMessage(): Locator {
    return this.page.getByRole('alert');
  }

  async logIn(username: string, password: string = PASSWORD): Promise<void> {
    await this.page.getByLabel('Username').fill(username);
    await this.page.getByLabel('Password').fill(password);
    await this.page.getByRole('button', { name: 'Log in' }).click();
  }

  async logInAs(username: string): Promise<void> {
    await this.logIn(username);
    await expect(this.page).toHaveURL(/products/);
  }
}
