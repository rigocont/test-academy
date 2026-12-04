// M2.1 Applied OOP for tests
// You will build a small test results report generator.
// You practice: abstract classes, inheritance, method overriding, composition and encapsulation.
// Run the tests with:  npx playwright test m2.1

export type Status = 'passed' | 'failed' | 'skipped';

export interface Result {
  name: string;
  status: Status;
  durationMs: number;
}

/**
 * 1. Abstract base class. summary() is already complete.
 *    Child classes MUST implement format().
 */
export abstract class Report {
  constructor(protected readonly title: string) {}

  abstract format(results: Result[]): string;

  /** Counts by status. Already complete. */
  summary(results: Result[]): Record<Status, number> {
    const count: Record<Status, number> = { passed: 0, failed: 0, skipped: 0 };
    for (const r of results) count[r.status]++;
    return count;
  }
}

/**
 * 2. Text report. format() returns:
 *      "<title>: 2 passed, 1 failed, 0 skipped"
 */
export class TextReport extends Report {
  format(results: Result[]): string {
    // TODO: use this.summary() and this.title
    return '';
  }
}

/**
 * 3. JSON report. format() returns JSON with this shape:
 *      { "title": "...", "summary": { "passed": 2, "failed": 1, "skipped": 0 }, "failedTests": ["test name"] }
 */
export class JsonReport extends Report {
  format(results: Result[]): string {
    // TODO
    return '';
  }
}

/**
 * 4. Overriding: a text report that also lists the slow tests (more than `limitMs`).
 *    Use super.format() and append at the end: " | slow: name1, name2"
 *    If there are no slow tests, return the same as TextReport.
 */
export class TextReportWithSlow extends TextReport {
  constructor(
    title: string,
    private readonly limitMs: number,
  ) {
    super(title);
  }

  override format(results: Result[]): string {
    // TODO
    return '';
  }
}

/**
 * 5. Composition: the run IS NOT a report, it HAS a report.
 *    It stores results with record() and generates the report with the format it was given.
 *    results() returns a COPY so nobody modifies the list from outside.
 */
export class Run {
  private list: Result[] = [];

  constructor(private readonly report: Report) {}

  record(result: Result): void {
    // TODO
  }

  results(): Result[] {
    // TODO
    return [];
  }

  generateReport(): string {
    // TODO
    return '';
  }

  /** true if no test failed. */
  succeeded(): boolean {
    // TODO
    return false;
  }
}
