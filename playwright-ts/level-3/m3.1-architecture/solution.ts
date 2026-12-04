export interface OrderLine {
  id: number;
  quantity: number;
}

export interface NewOrder {
  customer: string;
  zip: string;
  products: OrderLine[];
}

export class OrderBuilder {
  private customer = 'QA Customer';
  private zip = '06600';
  private lines: OrderLine[] = [];

  forCustomer(customer: string): this {
    this.customer = customer;
    return this;
  }

  withZip(zip: string): this {
    this.zip = zip;
    return this;
  }

  withProduct(id: number, quantity = 1): this {
    const existing = this.lines.find((l) => l.id === id);
    if (existing) existing.quantity += quantity;
    else this.lines.push({ id, quantity });
    return this;
  }

  build(): NewOrder {
    if (this.lines.length === 0) throw new Error('The order needs at least one product');
    return { customer: this.customer, zip: this.zip, products: this.lines.map((l) => ({ ...l })) };
  }
}

export async function retry<T>(fn: () => Promise<T>, attempts: number): Promise<T> {
  let lastError: unknown;
  for (let i = 0; i < attempts; i++) {
    try {
      return await fn();
    } catch (error) {
      lastError = error;
    }
  }
  throw lastError;
}

export abstract class Repository<T extends { id: number }> {
  protected items = new Map<number, T>();

  protected abstract validate(item: T): string | null;

  save(item: T): void {
    const error = this.validate(item);
    if (error) throw new Error(error);
    this.items.set(item.id, item);
  }

  get(id: number): T | undefined {
    return this.items.get(id);
  }

  all(): T[] {
    return [...this.items.values()];
  }
}

export interface User {
  id: number;
  email: string;
}

export class UsersRepository extends Repository<User> {
  protected validate(user: User): string | null {
    return user.email.includes('@') ? null : `Invalid email: ${user.email}`;
  }
}
