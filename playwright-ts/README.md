![Testing Practice · Test Automation Academy](../assets/brand/banner.jpg)

# Playwright + TypeScript track

Exercises and labs of the academy with **TypeScript and Playwright Test** (UI and API).
The theory is shared with the other track and lives in [`levels/`](../levels);
see [Tool tracks](../docs/02-tracks.md).

```bash
npm install
npx playwright install chromium
npm run test:level0            # Level 0 exercises
npx playwright test m1.3 --ui  # one module in UI mode
```

| Folder | What is in it |
|---|---|
| `level-0/` | `exercise.ts` per module, with `exercise.spec.ts` checking it |
| `level-1/` | `lab.spec.ts` per module, and `support.ts` with `logIn` and `unsolved` |
| `level-2/` | The academy framework (Page Objects, fixtures, API clients) and its labs |
| `level-3/` | Labs for environments, mocking, schemas, security and metrics |

The reference solutions are `solution.ts`, `solution.spec.ts` and `*.solution.ts`.
`npm run verify-solutions` runs every test with them.
