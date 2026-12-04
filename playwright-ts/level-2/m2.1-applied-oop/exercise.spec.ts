import { test, expect } from '@playwright/test';
import { Run, Report, JsonReport, TextReport, TextReportWithSlow, type Result } from './exercise';

const results: Result[] = [
  { name: 'successful login', status: 'passed', durationMs: 800 },
  { name: 'checkout', status: 'failed', durationMs: 4200 },
  { name: 'search', status: 'passed', durationMs: 3100 },
  { name: 'sales report', status: 'skipped', durationMs: 0 },
];

test('TextReport summarizes the results', () => {
  expect(new TextReport('Smoke').format(results)).toBe('Smoke: 2 passed, 1 failed, 1 skipped');
});

test('JsonReport includes summary and failed tests', () => {
  const json = JSON.parse(new JsonReport('Smoke').format(results));
  expect(json).toEqual({ title: 'Smoke', summary: { passed: 2, failed: 1, skipped: 1 }, failedTests: ['checkout'] });
});

test('TextReportWithSlow overrides format and reuses the parent one', () => {
  const report = new TextReportWithSlow('Smoke', 3000);
  expect(report.format(results)).toBe('Smoke: 2 passed, 1 failed, 1 skipped | slow: checkout, search');
  expect(report.format(results.slice(0, 1))).toBe('Smoke: 1 passed, 0 failed, 0 skipped');
  expect(report).toBeInstanceOf(TextReport);
  expect(report).toBeInstanceOf(Report);
});

test.describe('Run (composition)', () => {
  test('uses the format it receives', () => {
    const text = new Run(new TextReport('Regression'));
    const json = new Run(new JsonReport('Regression'));
    for (const r of results) {
      text.record(r);
      json.record(r);
    }
    expect(text.generateReport()).toContain('Regression: 2 passed');
    expect(JSON.parse(json.generateReport()).failedTests).toEqual(['checkout']);
  });

  test('succeeded is false if something failed', () => {
    const run = new Run(new TextReport('X'));
    run.record(results[0]);
    expect(run.succeeded()).toBe(true);
    run.record(results[1]);
    expect(run.succeeded()).toBe(false);
  });

  test('results() returns a copy', () => {
    const run = new Run(new TextReport('X'));
    run.record(results[0]);
    const copy = run.results();
    copy.push(results[1]);
    copy[0].status = 'failed';
    expect(run.results()).toHaveLength(1);
    expect(run.succeeded()).toBe(true);
  });
});
