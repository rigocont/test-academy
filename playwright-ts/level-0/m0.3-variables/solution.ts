export const testUser: string = 'standard';
export const port: number = 3000;
export const headlessMode: boolean = true;
export const baseUrl: string = `http://localhost:${port}`;
const timeoutSeconds = 30;
export const timeoutMs: number = timeoutSeconds * 1000;
export const message: string = `Testing as ${testUser} on ${baseUrl}`;
