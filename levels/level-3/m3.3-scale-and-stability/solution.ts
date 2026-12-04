export interface MeasuredTest {
  name: string;
  durationMs: number;
}

export function splitIntoShards(tests: MeasuredTest[], shards: number): string[][] {
  if (shards < 1) throw new Error('At least 1 shard is needed');
  const groups = Array.from({ length: shards }, () => ({ total: 0, names: [] as string[] }));
  const sorted = [...tests].sort((a, b) => b.durationMs - a.durationMs);
  for (const t of sorted) {
    let smallest = groups[0];
    for (const group of groups) if (group.total < smallest.total) smallest = group;
    smallest.total += t.durationMs;
    smallest.names.push(t.name);
  }
  return groups.map((g) => g.names);
}

export type Classification = 'stable' | 'flaky' | 'broken' | 'no data';

export function classifyTest(history: boolean[]): Classification {
  if (history.length === 0) return 'no data';
  if (history.every(Boolean)) return 'stable';
  if (history.every((r) => !r)) return 'broken';
  return 'flaky';
}

export function flakinessRate(histories: Record<string, boolean[]>): number {
  const classifications = Object.values(histories)
    .map(classifyTest)
    .filter((c) => c !== 'no data');
  if (classifications.length === 0) return 0;
  const flaky = classifications.filter((c) => c === 'flaky').length;
  return Math.round((flaky / classifications.length) * 1000) / 10;
}
