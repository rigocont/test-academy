# M3.2 Configuration and environments (12 h)

## Objective

Run the same suite in several environments by changing a single variable, with no secrets in the code
and without repeating the login in every test.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | `projects`: same code, different configuration (browser, environment, user) |
| 25 min | Environments: one configuration file, one `ENVIRONMENT` variable |
| 20 min | Secrets: local `.env`, CI secrets, never in the repo or in the logs |
| 25 min | `storageState` and setup projects with `dependencies` |

## Key concepts

```ts
// playwright.config.ts
const environment = loadEnvironment(process.env.ENVIRONMENT, process.env);
export default defineConfig({
  retries: environment.retries,
  use: { baseURL: environment.baseURL },
  projects: [
    { name: 'setup', testMatch: '**/*.setup.ts' },
    { name: 'chromium', dependencies: ['setup'], use: { storageState: 'playwright/.auth/standard.json' } },
  ],
});
```

```bash
ENVIRONMENT=qa npx playwright test          # Linux / macOS
$env:ENVIRONMENT="qa"; npx playwright test  # PowerShell
```

- **A single place** for the configuration of each environment. If the QA URL changes, you change one line.
- **Fail fast:** a misspelled environment name must break the run with a clear message, not run against local.
- **Secrets:** locally they go in `.env` (in `.gitignore`); in CI, in the repository *secrets*. If you print them
  to debug, mask them.
- **`storageState`:** the setup project logs in ONCE and saves cookies and `localStorage`.
  The tests load it and start with a session. In this repo the setup is `auth.setup.ts` and the state
  is saved in `playwright/.auth/` (ignored by git).
- `test.use({ storageState: { cookies: [], origins: [] } })` removes the session in a group of tests.
- **Read-only environments:** in staging or production the tests that create data are skipped:
  `test.skip(!environment.allowsWrites, 'staging is read-only')`.

## Lab (3 h + 6 h of practice)

1. Complete `exercise.ts` (`loadEnvironment` and `maskSecrets`).
2. Complete `lab.spec.ts` so it uses the saved session.
3. Run `npx playwright test m3.2`. Notice that the `level-3-setup` project runs first.
4. **Challenge:** connect `loadEnvironment` to a copy of `playwright.config.ts` and run the suite with
   `ENVIRONMENT=local` and with `BASE_URL=http://localhost:3100` (start a second server with
   `PORT=3100 npm run app`).

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level3/m3_2_configuration_and_environments/`, code in `selenium-java/src/main/java/academy/level3/m3_2_configuration_and_environments/Exercise.java`.
Run it with `mvn test -Dtest='academy/level3/m3_2_configuration_and_environments/**'` from `selenium-java/`.

Two parts:

1. `Exercise.java`: `loadEnvironment` and `maskSecrets`. In a real framework you would call `loadEnvironment(System.getenv("ENVIRONMENT"), System.getenv())`, or pass `-Denvironment=qa` to Maven.
2. `SessionReuseLabTest.java`: the Selenium version of `storageState`. `@BeforeAll` logs in once and copies `localStorage`. You write `restore()`, which puts it into each new browser.

## Review questions

1. Why is it a bad idea for an unknown environment to fall back to "local"?
2. What does `storageState` save and what does it NOT save?
3. Why does local have 0 retries?
4. A teammate pushes a token to the repo by mistake. What do you do, besides deleting it?
