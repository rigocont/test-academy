# M0.6 Arrays and objects (10 h)

## Objective

Handle test data as arrays of objects and transform it with `map`, `filter` and `find`.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Objects, `interface` and `type` |
| 20 min | Arrays: create, read, `push`, `length` |
| 35 min | `map`, `filter`, `find`, `sort` with the store's data |
| 15 min | JSON: the format API data arrives in |

## Key concepts

```ts
interface Product {
  id: number;
  name: string;
  price: number;
}

const products: Product[] = [
  { id: 1, name: 'Backpack', price: 899 },
  { id: 2, name: 'Mug', price: 249 },
];

products.map((p) => p.name);          // ['Backpack', 'Mug']           transforms each one
products.filter((p) => p.price < 500); // [{ id: 2, ... }]             keeps some of them
products.find((p) => p.id === 2);     // { id: 2, ... } or undefined   finds the first one

// JSON is text with the same shape as an object
const text = '{"id": 1, "name": "Backpack"}';
const object = JSON.parse(text);       // text → object
const again = JSON.stringify(object);  // object → text
```

## Lab (4 h)

Complete `exercise.ts` and run `npx playwright test m0.6`.

**Extra challenge:** with the store running (`npm run app`), open `http://localhost:3000/api/products`
in the browser. It is the same array as in the exercise, but in JSON.

**Selenium + Java track:** complete `academy/level0/m0_6_arrays_and_objects/Exercise.java` and run `mvn test -Dtest='academy/level0/m0_6_arrays_and_objects/**'`.

## Selenium + Java track

| TypeScript | Java |
|---|---|
| `const products: Product[] = [...]` | `List<Product> products = List.of(...)` |
| `{ id: 1, name: 'Mug' }` with an `interface` | `record Product(int id, String name, int price, String category)` |
| `products.map(p => p.name)` | `products.stream().map(Product::name).toList()` |
| `products.filter(p => p.price <= 500)` | `products.stream().filter(p -> p.price() <= 500).toList()` |
| `products.find(...)` (may be `undefined`) | `products.stream().filter(...).findFirst()` returns an `Optional` |

## Review questions

1. What does `find` return if it finds nothing? Why does it matter in a test?
2. What is the difference between `map` and `filter`?
3. What is an `interface` for?

## For the instructor

- Stress `interface`: in Level 1 they will type the API responses with the same thing.
