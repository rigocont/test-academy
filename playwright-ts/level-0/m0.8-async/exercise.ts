// M0.8 Asynchrony (introduction)
// The browser and APIs take time to respond. In Playwright almost everything returns
// a promise, and if you forget `await` the test moves on without waiting for the result.
// Run the tests with:  npx playwright test m0.8

/** Simulates a slow API. It is already done, do not change it. */
export function fetchUser(id: number): Promise<{ id: number; name: string }> {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (id === 1) resolve({ id: 1, name: 'Ana López' });
      else reject(new Error('User not found'));
    }, 200);
  });
}

/**
 * 1. BUG TO FIX: this function is missing something and returns
 *    "Hello, undefined". Fix it so it returns "Hello, Ana López".
 */
export async function greetUser(id: number): Promise<string> {
  const user: any = fetchUser(id); // ← there is a bug here
  return `Hello, ${user.name}`;
}

/**
 * 2. Fetches user 1 twice, one after the other,
 *    and returns both names in an array.
 */
export async function fetchTwice(): Promise<string[]> {
  // TODO
  return [];
}

/**
 * 3. If the user does not exist, fetchUser throws an error.
 *    Use try/catch to return "No user" in that case, or the name if it exists.
 */
export async function nameOrNothing(id: number): Promise<string> {
  // TODO
  return '';
}

/**
 * 4. Waits until `condition()` is true, checking every 50 ms,
 *    for at most `limitMs`. Returns true if it was met and false if time ran out.
 *    This is how Playwright's auto-waiting works inside.
 *    Tip: await new Promise((r) => setTimeout(r, 50)) waits 50 ms.
 */
export async function waitUntil(condition: () => boolean, limitMs: number): Promise<boolean> {
  // TODO
  return false;
}
