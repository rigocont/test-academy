// M3.1 Framework architecture: patterns and advanced OOP.
// Run the tests with:  npx playwright test m3.1

export interface OrderLine {
  id: number;
  quantity: number;
}

export interface NewOrder {
  customer: string;
  zip: string;
  products: OrderLine[];
}

/**
 * 1. Builder pattern: builds readable test data with valid default values.
 *
 *    const order = new OrderBuilder().forCustomer('Ana').withProduct(4, 2).build();
 *
 *    - Default values: customer "QA Customer", zip "06600", no products.
 *    - Each method returns `this` so calls can be chained.
 *    - withProduct() accumulates lines; if the same id is added twice, it adds up the quantity.
 *    - build() throws Error("The order needs at least one product") if there are no products,
 *      and returns a COPY (building twice gives two independent objects).
 */
export class OrderBuilder {
  forCustomer(customer: string): this {
    // TODO
    return this;
  }

  withZip(zip: string): this {
    // TODO
    return this;
  }

  withProduct(id: number, quantity = 1): this {
    // TODO
    return this;
  }

  build(): NewOrder {
    // TODO
    return { customer: '', zip: '', products: [] };
  }
}

/**
 * 2. Generics: retries an async function up to `attempts` times.
 *    If all of them fail, it throws the LAST error. It returns the value with its original type.
 *    Useful to prepare data against unstable services; NEVER to hide flaky tests.
 */
export async function retry<T>(fn: () => Promise<T>, attempts: number): Promise<T> {
  // TODO
  return fn();
}

/**
 * 3. Generic abstract class: an in-memory repository for test data.
 *    T is the entity type; all of them have an `id`.
 *    Subclasses define `validate()`. save() calls validate() and throws an Error with the message
 *    it returns if it is not null.
 */
export abstract class Repository<T extends { id: number }> {
  protected items = new Map<number, T>();

  protected abstract validate(item: T): string | null;

  save(item: T): void {
    // TODO
  }

  get(id: number): T | undefined {
    // TODO
    return undefined;
  }

  all(): T[] {
    // TODO
    return [];
  }
}

export interface User {
  id: number;
  email: string;
}

/** 4. Implement validate(): the email must include "@"; otherwise return "Invalid email: <email>". */
export class UsersRepository extends Repository<User> {
  protected validate(user: User): string | null {
    // TODO
    return 'not implemented';
  }
}
