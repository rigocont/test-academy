// M3.3 Scale and stability: parallelism, sharding and flaky tests.
// Run the tests with:  npx playwright test m3.3

export interface MeasuredTest {
  name: string;
  durationMs: number;
}

/**
 * 1. Split the tests into `shards` groups with a similar total duration.
 *    Algorithm (greedy): sort from slowest to fastest and put each test
 *    in the group with the LEAST accumulated time (on a tie, the one with the lowest index).
 *    Return an array of `shards` arrays with the names.
 *    If shards < 1 throw Error('At least 1 shard is needed').
 */
export function splitIntoShards(tests: MeasuredTest[], shards: number): string[][] {
  // TODO
  return [];
}

export type Classification = 'stable' | 'flaky' | 'broken' | 'no data';

/**
 * 2. Classify a test by its run history (true = passed).
 *    - No runs → "no data".
 *    - All passed → "stable". All failed → "broken". A mix → "flaky".
 */
export function classifyTest(history: boolean[]): Classification {
  // TODO
  return 'no data';
}

/**
 * 3. Flakiness rate of the suite: percentage of "flaky" tests among the ones
 *    that have data, rounded to 1 decimal. No tests with data → 0.
 *    flakinessRate({ a: [true], b: [true, false], c: [] }) → 50
 */
export function flakinessRate(histories: Record<string, boolean[]>): number {
  // TODO
  return -1;
}
