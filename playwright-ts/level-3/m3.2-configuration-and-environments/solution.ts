export type EnvironmentName = 'local' | 'dev' | 'qa' | 'staging';

export interface Environment {
  name: EnvironmentName;
  baseURL: string;
  retries: number;
  allowsWrites: boolean;
}

export const ENVIRONMENTS: Record<EnvironmentName, Omit<Environment, 'name'>> = {
  local: { baseURL: 'http://localhost:3000', retries: 0, allowsWrites: true },
  dev: { baseURL: 'https://dev.qa-store.example', retries: 1, allowsWrites: true },
  qa: { baseURL: 'https://qa.qa-store.example', retries: 2, allowsWrites: true },
  staging: { baseURL: 'https://staging.qa-store.example', retries: 2, allowsWrites: false },
};

export function loadEnvironment(value: string | undefined, variables: Record<string, string | undefined> = {}): Environment {
  const name = (value ?? '').trim().toLowerCase() || 'local';
  if (!(name in ENVIRONMENTS)) {
    throw new Error(`Unknown environment: "${value}". Use: ${Object.keys(ENVIRONMENTS).join(', ')}`);
  }
  const base = ENVIRONMENTS[name as EnvironmentName];
  return {
    name: name as EnvironmentName,
    ...base,
    baseURL: variables.BASE_URL || base.baseURL,
    retries: name === 'local' && variables.CI === 'true' ? 1 : base.retries,
  };
}

export function maskSecrets(variables: Record<string, string>): Record<string, string> {
  const sensitive = /TOKEN|PASSWORD|SECRET/i;
  const result: Record<string, string> = {};
  for (const [key, value] of Object.entries(variables)) {
    if (!sensitive.test(key)) result[key] = value;
    else result[key] = value.length <= 4 ? '****' : `****${value.slice(-4)}`;
  }
  return result;
}
