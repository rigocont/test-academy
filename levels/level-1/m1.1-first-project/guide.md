# M1.1 First Playwright project (6 h)

## Objective

Create a Playwright project from scratch, understand its files and run tests in several browsers.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 15 min | What Playwright is and what makes it different (auto-waiting, several browsers, API and UI) |
| 30 min | Demo: `npm init playwright@latest` in an empty folder |
| 25 min | Tour of `playwright.config.ts` and the `tests/` folder |
| 20 min | Running in the terminal, `--headed` and `--ui` |

## Key concepts

```text
my-project/
├── playwright.config.ts   ← configuration: browsers, baseURL, reports, timeouts
├── tests/
│   └── example.spec.ts    ← the tests (files ending in .spec.ts)
└── package.json
```

In this repo's `playwright.config.ts` notice:

| Option | What it does |
|---|---|
| `baseURL` | Lets you write `page.goto('/')` instead of the full URL |
| `projects` | Each project is a group of tests with its own configuration (here `level-0` and `level-1`) |
| `webServer` | Starts the practice store before running the tests |
| `trace`, `screenshot` | What evidence to keep when a test fails |

```bash
npx playwright test                    # all of them
npx playwright test m1.1               # only the files that match "m1.1"
npx playwright test --headed           # watching the browser
npx playwright test --ui               # UI mode: pick, run and see each step
npx playwright test --project=level-1  # one project
```

## Lab (4 h)

1. In a separate folder (outside this repo) create a project with `npm init playwright@latest`.
   Accept TypeScript and the `tests` folder. Run the example tests in the 3 browsers.
2. In this repo run `npx playwright test m1.1 --headed` and read the two finished tests.
3. Solve the `TODO` in `lab.spec.ts`.

## Review questions

1. What is `baseURL` for?
2. What is the difference between running in headless mode and `--headed`?
3. What does `webServer` do in the configuration?

## For the instructor

- If `npx playwright install` fails because of a corporate proxy, have the command with `HTTPS_PROXY` ready.
