# Presenter notes: M2.7 Collections and data

## Before the class

- Open `framework/data/products.csv` and `framework/data/generators.ts`.
- Have a small users JSON for the reading demo.

## Session script

1. **Where data lives (20 min).** In the code (few cases, readable), in files (many cases, edited by someone who does not code) or generated (must be unique). Ask for examples from their work for each one.
2. **JSON and CSV (25 min).** `readFileSync` + `JSON.parse`. For CSV: split lines, headers and columns. Show the edge cases: an empty line at the end, spaces, quotes.
3. **`Map` and `Set` (25 min).** Group products by category with `Map`. Find duplicate ids with `Set`. Compare with doing it with objects and arrays.
4. **Unique data (20 min).** `uniqueCustomer()`: why it includes time, process and counter. Run two tests in parallel that create a fixed "QA Customer" and show how the data gets mixed up.

## Common mistakes

- Relative paths that only work from one folder: use `import.meta.dirname` or paths from the project root.
- A CSV with an empty line at the end that turns into an empty record.
- Numbers from the CSV that stay as text (`'249'` instead of `249`).

## Reference answers

1. When there are many cases, when someone who does not code maintains them or when they are shared between suites.
2. It accepts any key type, keeps insertion order and has `size`, `has` and `get` without tricks.

## Wrap-up

Their `readCsv` is reused in M2.13: make sure they leave it well tested.
