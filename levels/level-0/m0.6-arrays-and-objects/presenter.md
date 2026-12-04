# Presenter notes: M0.6 Arrays and objects

## Before the class

- Start the store (`npm run app`) and open `http://localhost:3000/api/products` to connect the exercise with real data.
- Have the `interface Product` from the guide at hand.

## Session script

1. **Objects and `interface` (20 min).** Define `Product` and show how VS Code autocompletes `p.` and flags a misspelled property.
2. **Arrays (20 min).** Create, read by index, `push`, `length`. Ask what `products[10]` returns and let them try it.
3. **`map`, `filter`, `find`, `sort` (35 min).** With the store's 6 products: names (`map`), cheap ones (`filter`), product 4 (`find`), sort by price (`sort`). Stress that `sort` modifies the original array.
4. **JSON (15 min).** Open the API in the browser and show that it is the same array as text. `JSON.parse` and `JSON.stringify` in the console.

## Common mistakes

- Using the result of `find` without checking that it is not `undefined`.
- `sort()` without a compare function sorts numbers as text (`[10, 9].sort()` gives `[10, 9]`).
- Confusing `map` (same size, transforms) with `filter` (fewer elements, same objects).

## Reference answers

1. `undefined`. If the test does not check it, it fails later with a confusing error like "cannot read properties of undefined".
2. `map` transforms each element; `filter` keeps the ones that meet a condition.
3. It describes the shape of an object so TypeScript validates properties and types.

## Wrap-up

Mention that in Level 1 they will type the API responses with an `interface` just like this one.
