export interface Item {
  name: string;
  price: number;
  quantity: number;
}

export class Cart {
  private items: Item[] = [];

  add(name: string, price: number): void {
    const existing = this.items.find((i) => i.name === name);
    if (existing) {
      existing.quantity += 1;
    } else {
      this.items.push({ name, price, quantity: 1 });
    }
  }

  remove(name: string): void {
    this.items = this.items.filter((i) => i.name !== name);
  }

  totalQuantity(): number {
    let total = 0;
    for (const i of this.items) total += i.quantity;
    return total;
  }

  total(): number {
    let total = 0;
    for (const i of this.items) total += i.price * i.quantity;
    return total;
  }

  empty(): void {
    this.items = [];
  }

  list(): Item[] {
    return this.items.map((i) => ({ ...i }));
  }
}

export class User {
  locked = false;

  constructor(
    public name: string,
    private password: string,
  ) {}

  lock(): void {
    this.locked = true;
  }

  canLogIn(password: string): boolean {
    return !this.locked && password === this.password;
  }
}
