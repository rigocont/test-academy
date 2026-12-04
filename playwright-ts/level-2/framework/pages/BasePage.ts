import type { Locator, Page } from '@playwright/test';
import { Header } from '../components/Header';

/**
 * Base class for every page. Already complete.
 * Each child page defines its `path` and inherits open(), title and header.
 */
export abstract class BasePage {
  abstract readonly path: string;
  readonly header: Header;

  constructor(protected readonly page: Page) {
    this.header = new Header(page);
  }

  /** The page's main heading (h1). */
  get title(): Locator {
    return this.page.getByRole('heading', { level: 1 });
  }

  async open() {
    await this.page.goto(this.path);
  }
}
