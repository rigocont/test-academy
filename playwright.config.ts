import { defineConfig, devices } from '@playwright/test';

const PORT = Number(process.env.PORT ?? 3000);

export default defineConfig({
  // Learners work in exercise.spec.ts, lab.spec.ts and in their final-project/ folder.
  // The solutions (solution.ts, solution.spec.ts and *.solution.ts files) are only used
  // with `npm run verify-solutions`.
  testMatch: ['**/exercise.spec.ts', '**/lab.spec.ts', '**/final-project/*.spec.ts'],
  fullyParallel: true,
  reporter: [['list'], ['html', { open: 'never' }]],
  use: {
    baseURL: `http://localhost:${PORT}`,
    trace: 'retain-on-failure',
    screenshot: 'only-on-failure',
  },
  projects: [
    {
      name: 'level-0',
      testDir: './playwright-ts/level-0',
    },
    {
      name: 'level-1',
      testDir: './playwright-ts/level-1',
      use: { ...devices['Desktop Chrome'] },
    },
    {
      name: 'level-2',
      testDir: './playwright-ts/level-2',
      use: { ...devices['Desktop Chrome'] },
    },
    {
      // Logs in once and saves the state in playwright/.auth/ (see M3.2).
      name: 'level-3-setup',
      testDir: './playwright-ts/level-3',
      testMatch: '**/*.setup.ts',
    },
    {
      name: 'level-3',
      testDir: './playwright-ts/level-3',
      dependencies: ['level-3-setup'],
      use: { ...devices['Desktop Chrome'] },
    },
  ],
  webServer: {
    command: 'node app/server.mjs',
    url: `http://localhost:${PORT}/health`,
    reuseExistingServer: !process.env.CI,
    env: { PORT: String(PORT) },
  },
});
