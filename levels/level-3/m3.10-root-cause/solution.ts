export type FailureType = 'locator' | 'timeout' | 'assertion' | 'network' | 'server' | 'unknown';

const RULES: [FailureType, RegExp][] = [
  ['network', /net::ERR_|ECONNREFUSED/i],
  ['server', /(received:?|status)\s*5\d\d\b/i],
  ['locator', /strict mode violation|resolved to 0 elements|element\(s\) not found/i],
  ['timeout', /timeout.*exceeded/is],
  ['assertion', /expect\(/i],
];

export function classifyFailure(message: string): FailureType {
  return RULES.find(([, rule]) => rule.test(message))?.[0] ?? 'unknown';
}

export function groupFailures(messages: string[]): { type: FailureType; count: number }[] {
  const counts = new Map<FailureType, number>();
  for (const message of messages) {
    const type = classifyFailure(message);
    counts.set(type, (counts.get(type) ?? 0) + 1);
  }
  return [...counts.entries()]
    .map(([type, count]) => ({ type, count }))
    .sort((a, b) => b.count - a.count || a.type.localeCompare(b.type));
}
