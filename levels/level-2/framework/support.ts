/**
 * Marks code you have not solved yet. Delete the call when you write your implementation.
 */
export function unsolved(instruction: string): never {
  throw new Error(`Unsolved: ${instruction}`);
}

/** Password of every user in the practice store. */
export const PASSWORD = 'secret123';
