// M0.3 Variables and types
// Fill in each variable with the value the comment asks for.
// Run the tests with:  npx playwright test m0.3

// 1. The name of the store's test user: "standard"
export const testUser: string = '';

// 2. The port where the practice store runs: 3000
export const port: number = 0;

// 3. Do the tests run in headless mode? It must be true.
export const headlessMode: boolean = false;

// 4. The base URL, built with a template string using `port`:
//    "http://localhost:3000"
export const baseUrl: string = '';

// 5. The maximum wait time in seconds (30) converted to milliseconds.
const timeoutSeconds = 30;
export const timeoutMs: number = 0;

// 6. A message built with a template string using `testUser` and `baseUrl`:
//    "Testing as standard on http://localhost:3000"
export const message: string = '';
