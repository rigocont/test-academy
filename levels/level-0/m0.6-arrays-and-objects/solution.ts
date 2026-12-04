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

export function names(list: Product[]): string[] {
  return list.map((p) => p.name);
}

export function upToPrice(list: Product[], max: number): Product[] {
  return list.filter((p) => p.price <= max);
}

export function findById(list: Product[], id: number): Product | undefined {
  return list.find((p) => p.id === id);
}

export function categoryNames(list: Product[], category: string): string[] {
  return list
    .filter((p) => p.category === category)
    .map((p) => p.name)
    .sort();
}

export interface User {
  name: string;
  email: string;
  role: string;
}

export function createUser(name: string, role: string = 'qa'): User {
  return { name, email: `${name.toLowerCase()}@example.com`, role };
}
