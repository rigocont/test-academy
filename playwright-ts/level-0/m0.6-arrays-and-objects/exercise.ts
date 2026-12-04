// M0.6 Arrays and objects
// Test data is almost always an array of objects. Here you practice
// map, filter and find with the practice store's products.
// Run the tests with:  npx playwright test m0.6

export interface Product {
  id: number;
  name: string;
  price: number;
  category: string;
}

export const products: Product[] = [
  { id: 1, name: 'Travel backpack', price: 899, category: 'accessories' },
  { id: 2, name: 'Desk lamp', price: 459, category: 'home' },
  { id: 3, name: 'Wireless headphones', price: 1299, category: 'electronics' },
  { id: 4, name: 'Thermal mug', price: 249, category: 'home' },
  { id: 5, name: 'Mechanical keyboard', price: 1599, category: 'electronics' },
  { id: 6, name: 'Notebook', price: 99, category: 'stationery' },
];

/** 1. Returns only the names. Use map. */
export function names(list: Product[]): string[] {
  // TODO
  return [];
}

/** 2. Returns the products with a price less than or equal to the maximum. Use filter. */
export function upToPrice(list: Product[], max: number): Product[] {
  // TODO
  return [];
}

/** 3. Finds a product by id. If it does not exist it returns undefined. Use find. */
export function findById(list: Product[], id: number): Product | undefined {
  // TODO
  return undefined;
}

/** 4. Returns the names in a category, sorted alphabetically. Combine filter, map and sort. */
export function categoryNames(list: Product[], category: string): string[] {
  // TODO
  return [];
}

/**
 * 5. Creates a new test user object.
 *    The email is built from the lowercase name: "Ana" → "ana@example.com".
 *    The role is "qa" unless another one is given.
 */
export interface User {
  name: string;
  email: string;
  role: string;
}

export function createUser(name: string, role: string = 'qa'): User {
  // TODO
  return { name: '', email: '', role: '' };
}
