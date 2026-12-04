// M0.5 Functions
// First read the tests in exercise.spec.ts: they tell you what each function is expected to do.
// Run the tests with:  npx playwright test m0.5

/**
 * 1. Valid if it has exactly one "@", something before it,
 *    and a "." in the domain that is neither at the start nor at the end.
 *    Tip: email.split('@') returns an array with the parts.
 */
export function isValidEmail(email: string): boolean {
  // TODO
  return false;
}

/**
 * 2. 1299 → "$1,299 MXN"
 *    Tip: amount.toLocaleString('en-US') adds the commas.
 */
export function formatPrice(amount: number): string {
  // TODO
  return '';
}

/**
 * 3. Adds up the prices and applies a percentage discount.
 *    The discount is optional: if it is not passed, it is 0 (default parameter).
 *    calculateTotal([100, 200], 10) → 270
 */
export function calculateTotal(prices: number[], discount: number = 0): number {
  // TODO
  return -1;
}

/**
 * 4. Arrow function.
 *    testName("login", "locked user") → "[login] locked user"
 */
export const testName = (module: string, testCase: string): string => {
  // TODO
  return '';
};

/**
 * 5. Challenge: a function that uses other functions.
 *    It receives a list of emails and returns only the invalid ones.
 *    Use isValidEmail inside a loop.
 */
export function invalidEmails(emails: string[]): string[] {
  // TODO
  return [];
}
