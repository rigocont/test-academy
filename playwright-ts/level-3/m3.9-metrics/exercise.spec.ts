import { test, expect } from '@playwright/test';
import { MetricsReporter, type TestCaseLike, type TestResultLike } from './exercise';

function testCase(title: string, outcome: ReturnType<TestCaseLike['outcome']>): TestCaseLike {
  return { titlePath: () => ['', 'level-3', 'store.spec.ts', title], outcome: () => outcome };
}
const attempt = (duration: number, status: TestResultLike['status'], retry = 0): TestResultLike => ({
  duration,
  status,
  retry,
});

test('with no tests the summary is all zeros', () => {
  expect(new MetricsReporter().summary()).toEqual({
    total: 0, passed: 0, failed: 0, flaky: 0, skipped: 0, successRate: 0, slowest: [],
  });
});

test('counts each test only once even if it has retries', () => {
  const reporter = new MetricsReporter();
  const flaky = testCase('payment', 'flaky');
  reporter.onTestEnd(flaky, attempt(100, 'failed'));
  reporter.onTestEnd(flaky, attempt(120, 'passed', 1));
  reporter.onTestEnd(testCase('login', 'expected'), attempt(50, 'passed'));

  const summary = reporter.summary();
  expect(summary.total).toBe(2);
  expect(summary.flaky).toBe(1);
  expect(summary.passed).toBe(1);
});

test('calculates the success rate and classifies', () => {
  const reporter = new MetricsReporter();
  reporter.onTestEnd(testCase('a', 'expected'), attempt(10, 'passed'));
  reporter.onTestEnd(testCase('b', 'unexpected'), attempt(10, 'failed'));
  reporter.onTestEnd(testCase('c', 'skipped'), attempt(0, 'skipped'));
  const summary = reporter.summary();
  expect(summary).toMatchObject({ passed: 1, failed: 1, skipped: 1, successRate: 33.3 });
});

test('lists the 3 slowest by adding up their attempts', () => {
  const reporter = new MetricsReporter();
  const retried = testCase('checkout', 'flaky');
  reporter.onTestEnd(testCase('fast', 'expected'), attempt(5, 'passed'));
  reporter.onTestEnd(testCase('slow', 'expected'), attempt(900, 'passed'));
  reporter.onTestEnd(retried, attempt(600, 'failed'));
  reporter.onTestEnd(retried, attempt(600, 'passed', 1));
  reporter.onTestEnd(testCase('medium', 'expected'), attempt(300, 'passed'));
  expect(reporter.summary().slowest).toEqual([
    'level-3 › store.spec.ts › checkout',
    'level-3 › store.spec.ts › slow',
    'level-3 › store.spec.ts › medium',
  ]);
});
