// M3.10 Root cause analysis: classify first, then investigate.
// When CI wakes up with 40 failures, grouping them by type tells you where to start.
// Run the tests with:  npx playwright test m3.10

export type FailureType = 'locator' | 'timeout' | 'assertion' | 'network' | 'server' | 'unknown';

/**
 * 1. Classify the error message of a Playwright test. Check in this order
 *    (the first one that matches wins, case-insensitive):
 *    - "network":   net::ERR_   or   ECONNREFUSED
 *    - "server":    a 5xx status in the text, for example "Received: 500" or "status 503"
 *    - "locator":   "strict mode violation"  or  "resolved to 0 elements"  or  "element(s) not found"
 *    - "timeout":   "Timeout"  followed at some point by "exceeded"
 *    - "assertion": "expect(" in the message
 *    - if nothing matches: "unknown"
 */
export function classifyFailure(message: string): FailureType {
  // TODO
  return 'unknown';
}

/**
 * 2. Group failures and return the types sorted by count (highest first).
 *    Ties: alphabetical order of the type.
 *    groupFailures(['net::ERR_FAILED', 'Timeout 5000ms exceeded', 'net::ERR_ABORTED'])
 *      → [{ type: 'network', count: 2 }, { type: 'timeout', count: 1 }]
 */
export function groupFailures(messages: string[]): { type: FailureType; count: number }[] {
  // TODO
  return [];
}
