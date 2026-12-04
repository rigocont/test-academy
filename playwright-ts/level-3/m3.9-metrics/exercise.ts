// M3.9 Quality metrics with your own reporter.
// Playwright calls a reporter on every event of the run (onBegin, onTestEnd, onEnd...).
// Here you build the part that calculates metrics. The tests pass it fake objects with the
// same shape as the real ones, so you do not need to run Playwright to test it.
// Run the tests with:  npx playwright test m3.9
//
// To use it for real (see the guide): create metrics-reporter.ts with
//   export default class implements Reporter { ... } and add it in playwright.config.ts:
//   reporter: [['list'], ['./metrics-reporter.ts']]

/** What we use from TestCase (@playwright/test/reporter). */
export interface TestCaseLike {
  titlePath(): string[];
  outcome(): 'expected' | 'unexpected' | 'flaky' | 'skipped';
}

/** What we use from TestResult (@playwright/test/reporter). */
export interface TestResultLike {
  duration: number;
  status: 'passed' | 'failed' | 'timedOut' | 'skipped' | 'interrupted';
  retry: number;
}

export interface Summary {
  total: number;
  passed: number;
  failed: number;
  flaky: number;
  skipped: number;
  /** Percentage of tests that passed (including the flaky ones), with 1 decimal. No tests → 0. */
  successRate: number;
  /** Names (titlePath without empty parts, joined with " › ") of the 3 slowest tests, from slowest down. */
  slowest: string[];
}

export class MetricsReporter {
  /**
   * 1. Playwright calls onTestEnd once per ATTEMPT. If a test fails and passes on the retry,
   *    it arrives twice. Keep only the last attempt of each test (use the test case as the key)
   *    and add up the duration of all its attempts.
   */
  onTestEnd(testCase: TestCaseLike, result: TestResultLike): void {
    // TODO
  }

  /**
   * 2. Classify each test with testCase.outcome():
   *    expected → passed, flaky → flaky, unexpected → failed, skipped → skipped.
   */
  summary(): Summary {
    // TODO
    return { total: 0, passed: 0, failed: 0, flaky: 0, skipped: 0, successRate: -1, slowest: [] };
  }
}
