# Presenter notes: M3.2 Configuration and environments

## Before the class

- Run `npx playwright test m3.2` with the solutions so that `playwright/.auth/standard.json` exists and you can open it.
- Start a second server with `PORT=3100 npm run app` for the `BASE_URL` demo.

## Session script

1. **`projects` (20 min).** Same code, different configuration. Walk through the projects in the repo's `playwright.config.ts`, including `level-3-setup` with `dependencies`.
2. **Environments (25 min).** Explain `loadEnvironment`: a single place for the URLs, one `ENVIRONMENT` variable to choose. Run with a misspelled name and show why it must fail instead of falling back to local.
3. **Secrets (20 min).** `.env` in `.gitignore` for local, repository *secrets* for CI. If they are printed, they are masked with `maskSecrets`. What to do if a token reaches the repo: revoke it, not just delete it.
4. **`storageState` (25 min).** Open `auth.setup.ts` and the JSON file it generates: cookies and `localStorage` with the token. Show a test that starts with a session and the group that removes it with `storageState: { cookies: [], origins: [] }`.

## Common mistakes

- Pushing `playwright/.auth/` to the repo: it contains valid tokens.
- An unknown environment that silently falls back to local.
- Sessions that expire during long runs: the setup must run on every execution.

## Reference answers

1. Because the suite would run against the wrong environment and give false results (green on local while you think it is staging).
2. It saves cookies and `localStorage` for each origin. It does not save `sessionStorage`, the server state or what is in the page's memory.
3. To see failures right away while you develop; a retry would hide flaky tests.
4. Revoke the token right away, tell the owner of the system, check whether it was used and clean the history if the policy asks for it. Deleting the file is not enough: it is still in the history.

## Wrap-up

Challenge: connect `loadEnvironment` to a copy of the configuration and run against the server on port 3100.
