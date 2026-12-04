export interface TestCaseLike {
  titlePath(): string[];
  outcome(): 'expected' | 'unexpected' | 'flaky' | 'skipped';
}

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
  successRate: number;
  slowest: string[];
}

export class MetricsReporter {
  private readonly durations = new Map<TestCaseLike, number>();

  onTestEnd(testCase: TestCaseLike, result: TestResultLike): void {
    this.durations.set(testCase, (this.durations.get(testCase) ?? 0) + result.duration);
  }

  summary(): Summary {
    const cases = [...this.durations.keys()];
    const count = (o: ReturnType<TestCaseLike['outcome']>) => cases.filter((c) => c.outcome() === o).length;
    const passed = count('expected');
    const flaky = count('flaky');
    const total = cases.length;
    const slowest = [...this.durations.entries()]
      .sort((a, b) => b[1] - a[1])
      .slice(0, 3)
      .map(([testCase]) => testCase.titlePath().filter(Boolean).join(' › '));
    return {
      total,
      passed,
      failed: count('unexpected'),
      flaky,
      skipped: count('skipped'),
      successRate: total === 0 ? 0 : Math.round(((passed + flaky) / total) * 1000) / 10,
      slowest,
    };
  }
}
