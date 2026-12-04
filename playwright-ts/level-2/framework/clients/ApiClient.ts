import { expect, type APIRequestContext } from '@playwright/test';
import { PASSWORD } from '../support';

/**
 * Gets a token from the store's API. Already complete.
 */
export async function getToken(request: APIRequestContext, username = 'standard'): Promise<string> {
  const response = await request.post('/api/login', { data: { username, password: PASSWORD } });
  await expect(response, 'could not log in through the API').toBeOK();
  const { token } = await response.json();
  return token;
}

/**
 * Base class for the API clients. Already complete.
 * Adds the Authorization header to every request.
 */
export abstract class ApiClient {
  constructor(
    protected readonly request: APIRequestContext,
    private readonly token: string,
  ) {}

  protected get headers() {
    return { Authorization: `Bearer ${this.token}` };
  }

  protected get(path: string, params?: Record<string, string | number>) {
    return this.request.get(path, { headers: this.headers, params });
  }

  protected post(path: string, data: unknown) {
    return this.request.post(path, { headers: this.headers, data });
  }

  protected patch(path: string, data: unknown) {
    return this.request.patch(path, { headers: this.headers, data });
  }

  protected put(path: string, data: unknown) {
    return this.request.put(path, { headers: this.headers, data });
  }

  protected delete(path: string) {
    return this.request.delete(path, { headers: this.headers });
  }
}
