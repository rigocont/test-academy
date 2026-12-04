// M0.4 Conditionals and loops
// Complete the body of each function. Do not change the names or the parameters.
// Run the tests with:  npx playwright test m0.4

/**
 * 1. Classifies an HTTP status code.
 *    200–299 → "success", 300–399 → "redirect", 400–499 → "client-error",
 *    500–599 → "server-error", anything else → "unknown".
 */
export function classifyStatus(code: number): string {
  // TODO
  return '';
}

/**
 * 2. Validates the age on a sign-up form (boundary values).
 *    It is valid if it is between 18 and 99, both included.
 */
export function isValidAge(age: number): boolean {
  // TODO
  return false;
}

/**
 * 3. Counts how many tests passed in a list of results.
 *    Example: ["passed", "failed", "passed"] → 2
 *    Use a for...of loop.
 */
export function countPassed(results: string[]): number {
  // TODO
  return -1;
}

/**
 * 4. Returns the browser name for a Playwright project using switch.
 *    "chromium" → "Chrome", "firefox" → "Firefox", "webkit" → "Safari",
 *    anything else → "Not supported".
 */
export function browserName(project: string): string {
  // TODO
  return '';
}

/**
 * 5. Generates the names of N test cases using a classic for loop.
 *    generateCases(3) → ["Case 1", "Case 2", "Case 3"]
 */
export function generateCases(count: number): string[] {
  const cases: string[] = [];
  // TODO
  return cases;
}
