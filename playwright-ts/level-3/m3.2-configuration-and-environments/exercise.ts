// M3.2 Configuration and environments
// A framework runs in several environments. The configuration of each one lives in a single place
// and is chosen with an environment variable:  ENVIRONMENT=qa npx playwright test
// Run the tests with:  npx playwright test m3.2

export type EnvironmentName = 'local' | 'dev' | 'qa' | 'staging';

export interface Environment {
  name: EnvironmentName;
  baseURL: string;
  /** Retries in CI. Always 0 locally so failures show up right away. */
  retries: number;
  /** Are tests that create or delete data allowed? Not in staging. */
  allowsWrites: boolean;
}

export const ENVIRONMENTS: Record<EnvironmentName, Omit<Environment, 'name'>> = {
  local: { baseURL: 'http://localhost:3000', retries: 0, allowsWrites: true },
  dev: { baseURL: 'https://dev.qa-store.example', retries: 1, allowsWrites: true },
  qa: { baseURL: 'https://qa.qa-store.example', retries: 2, allowsWrites: true },
  staging: { baseURL: 'https://staging.qa-store.example', retries: 2, allowsWrites: false },
};

/**
 * 1. Returns the configuration of the requested environment.
 *    - No value (undefined or '') → "local".
 *    - Accepts uppercase and spaces: " QA " → "qa".
 *    - An unknown name throws Error('Unknown environment: "<value>". Use: local, dev, qa, staging')
 *    - `variables` allows overrides: BASE_URL changes baseURL; in local, CI=true makes retries 1.
 */
export function loadEnvironment(value: string | undefined, variables: Record<string, string | undefined> = {}): Environment {
  // TODO
  return { name: 'local', baseURL: '', retries: -1, allowsWrites: true };
}

/**
 * 2. Never print secrets in the CI logs.
 *    Mask the values of the keys that contain TOKEN, PASSWORD or SECRET
 *    (case-insensitive), keeping only the last 4 characters: "****ab12".
 *    If the value has 4 characters or fewer, return "****".
 */
export function maskSecrets(variables: Record<string, string>): Record<string, string> {
  // TODO
  return {};
}
