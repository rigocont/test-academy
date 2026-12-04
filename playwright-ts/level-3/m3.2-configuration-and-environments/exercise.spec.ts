import { test, expect } from '@playwright/test';
import { loadEnvironment, maskSecrets } from './exercise';

test.describe('loadEnvironment', () => {
  test('with no value it uses local', () => {
    expect(loadEnvironment(undefined)).toEqual({ name: 'local', baseURL: 'http://localhost:3000', retries: 0, allowsWrites: true });
    expect(loadEnvironment('').name).toBe('local');
  });

  test('normalizes the name', () => {
    expect(loadEnvironment(' QA ').name).toBe('qa');
  });

  test('staging does not allow writes', () => {
    expect(loadEnvironment('staging').allowsWrites).toBe(false);
  });

  test('an unknown name fails with a useful message', () => {
    expect(() => loadEnvironment('prod')).toThrow('Unknown environment: "prod". Use: local, dev, qa, staging');
  });

  test('BASE_URL overrides the URL', () => {
    expect(loadEnvironment('qa', { BASE_URL: 'http://localhost:4000' }).baseURL).toBe('http://localhost:4000');
  });

  test('in CI, local retries once', () => {
    expect(loadEnvironment('local', { CI: 'true' }).retries).toBe(1);
    expect(loadEnvironment('qa', { CI: 'true' }).retries).toBe(2);
  });
});

test('maskSecrets keeps only the last 4 characters', () => {
  expect(
    maskSecrets({ ENVIRONMENT: 'qa', API_TOKEN: 'tk-1234abcd', db_password: 'abc', ClientSecret: 'zzzz9999' }),
  ).toEqual({ ENVIRONMENT: 'qa', API_TOKEN: '****abcd', db_password: '****', ClientSecret: '****9999' });
});
