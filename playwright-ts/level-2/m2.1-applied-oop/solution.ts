export type Status = 'passed' | 'failed' | 'skipped';

export interface Result {
  name: string;
  status: Status;
  durationMs: number;
}

export abstract class Report {
  constructor(protected readonly title: string) {}

  abstract format(results: Result[]): string;

  summary(results: Result[]): Record<Status, number> {
    const count: Record<Status, number> = { passed: 0, failed: 0, skipped: 0 };
    for (const r of results) count[r.status]++;
    return count;
  }
}

export class TextReport extends Report {
  format(results: Result[]): string {
    const s = this.summary(results);
    return `${this.title}: ${s.passed} passed, ${s.failed} failed, ${s.skipped} skipped`;
  }
}

export class JsonReport extends Report {
  format(results: Result[]): string {
    return JSON.stringify({
      title: this.title,
      summary: this.summary(results),
      failedTests: results.filter((r) => r.status === 'failed').map((r) => r.name),
    });
  }
}

export class TextReportWithSlow extends TextReport {
  constructor(
    title: string,
    private readonly limitMs: number,
  ) {
    super(title);
  }

  override format(results: Result[]): string {
    const base = super.format(results);
    const slow = results.filter((r) => r.durationMs > this.limitMs).map((r) => r.name);
    return slow.length ? `${base} | slow: ${slow.join(', ')}` : base;
  }
}

export class Run {
  private list: Result[] = [];

  constructor(private readonly report: Report) {}

  record(result: Result): void {
    this.list.push(result);
  }

  results(): Result[] {
    return this.list.map((r) => ({ ...r }));
  }

  generateReport(): string {
    return this.report.format(this.list);
  }

  succeeded(): boolean {
    return this.list.every((r) => r.status !== 'failed');
  }
}
