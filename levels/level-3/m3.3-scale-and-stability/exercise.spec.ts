import { test, expect } from '@playwright/test';
import { splitIntoShards, classifyTest, flakinessRate } from './exercise';

test.describe('splitIntoShards', () => {
  test('balances the duration between groups', () => {
    const tests = [
      { name: 'a', durationMs: 50 },
      { name: 'b', durationMs: 40 },
      { name: 'c', durationMs: 30 },
      { name: 'd', durationMs: 20 },
      { name: 'e', durationMs: 10 },
    ];
    expect(splitIntoShards(tests, 2)).toEqual([
      ['a', 'd', 'e'],
      ['b', 'c'],
    ]);
  });

  test('with more shards than tests it leaves empty groups', () => {
    expect(splitIntoShards([{ name: 'a', durationMs: 5 }], 3)).toEqual([['a'], [], []]);
  });

  test('does not accept 0 shards', () => {
    expect(() => splitIntoShards([], 0)).toThrow('At least 1 shard is needed');
  });

  test('does not change the original array', () => {
    const tests = [
      { name: 'fast', durationMs: 1 },
      { name: 'slow', durationMs: 9 },
    ];
    expect(splitIntoShards(tests, 1)).toEqual([['slow', 'fast']]);
    expect(tests[0].name).toBe('fast');
  });
});

test('classifyTest', () => {
  expect(classifyTest([])).toBe('no data');
  expect(classifyTest([true, true])).toBe('stable');
  expect(classifyTest([false, false])).toBe('broken');
  expect(classifyTest([true, false, true])).toBe('flaky');
});

test('flakinessRate', () => {
  expect(flakinessRate({ a: [true], b: [true, false], c: [] })).toBe(50);
  expect(flakinessRate({ a: [true], b: [false], c: [true, false] })).toBe(33.3);
  expect(flakinessRate({})).toBe(0);
});
