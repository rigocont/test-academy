// M2.7 Collections and data
// Read test data from files and organize it with Map and Set.
// Run the tests with:  npx playwright test m2.7

export interface ProductRow {
  id: number;
  name: string;
  price: number;
  category: string;
}

/**
 * 1. Converts a CSV with a header into objects.
 *    - The first line holds the column names.
 *    - Ignore empty lines and spaces around each value.
 *    - id and price are converted to number.
 */
export function readCsv(text: string): ProductRow[] {
  // TODO
  return [];
}

/** 2. Groups the products by category using a Map<category, ProductRow[]>. */
export function groupByCategory(products: ProductRow[]): Map<string, ProductRow[]> {
  // TODO
  return new Map();
}

/** 3. Returns the categories without repeats, in the order they appear. Use a Set. */
export function uniqueCategories(products: ProductRow[]): string[] {
  // TODO
  return [];
}

/**
 * 4. Finds the repeated ids (useful to check that an API does not return duplicates).
 *    Returns each repeated id only once, in ascending order.
 */
export function duplicateIds(ids: number[]): number[] {
  // TODO
  return [];
}

/**
 * 5. Compares what you expected against what the app returned and lists the price differences.
 *    Returns texts like "Thermal mug: expected 249, received 259".
 *    If an expected product is not in `received`, add "Travel backpack: not found".
 */
export function priceDifferences(expected: ProductRow[], received: ProductRow[]): string[] {
  // TODO
  return [];
}
