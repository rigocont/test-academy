// M0.7 Basic classes
// A class brings together data (properties) and actions (methods).
// In Level 2 you will use this very same thing to build Page Objects.
// Run the tests with:  npx playwright test m0.7

export interface Item {
  name: string;
  price: number;
  quantity: number;
}

export class Cart {
  // The item list starts empty. It is private: it only changes through the methods.
  private items: Item[] = [];

  /**
   * 1. Adds an item. If there is already one with the same name,
   *    just add 1 to its quantity instead of adding it again.
   */
  add(name: string, price: number): void {
    // TODO
  }

  /** 2. Removes the item with that name (all of its units). */
  remove(name: string): void {
    // TODO
  }

  /** 3. Total units in the cart (sum of quantities). */
  totalQuantity(): number {
    // TODO
    return -1;
  }

  /** 4. Total to pay: sum of price × quantity. */
  total(): number {
    // TODO
    return -1;
  }

  /** 5. Leaves the cart empty. */
  empty(): void {
    // TODO
  }

  /** Already done: returns a copy of the list so it can be checked. */
  list(): Item[] {
    return this.items.map((i) => ({ ...i }));
  }
}

/**
 * 6. Challenge: complete the User class.
 *    - The constructor receives name and password and stores them.
 *    - locked starts as false.
 *    - canLogIn(password) is true only if the user is not locked and the password matches.
 */
export class User {
  locked = false;

  constructor(
    public name: string,
    private password: string,
  ) {}

  lock(): void {
    // TODO
  }

  canLogIn(password: string): boolean {
    // TODO
    return false;
  }
}
