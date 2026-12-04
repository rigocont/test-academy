import { expect, type Locator } from '@playwright/test';
import { BasePage } from './BasePage';
import { PASSWORD, unsolved } from '../support';

// M2.2: complete this Page Object. The tests in m2.2-page-object-model/lab.spec.ts guide you.

export class LoginPage extends BasePage {
  readonly path = '/';

  /** The form's error message (it has role="alert"). */
  get errorMessage(): Locator {
    return unsolved('LoginPage.errorMessage');
  }

  /** Fills in username and password and clicks "Log in". Does not check the result. */
  async logIn(username: string, password: string = PASSWORD): Promise<void> {
    unsolved('LoginPage.logIn');
  }

  /** Logs in and waits to reach the products page. */
  async logInAs(username: string): Promise<void> {
    unsolved('LoginPage.logInAs');
  }
}
