# M1.1 First automation project (6 h)

## Objective

Create a test automation project from scratch (Playwright or Selenium, depending on your track), understand its files and run tests in several browsers.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 15 min | What Playwright and Selenium are and how they differ (auto-waiting vs explicit waits, browsers, API and UI) |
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

**Selenium + Java track:** read and run `selenium-java/src/test/java/academy/level1/m1_1_first_project/FirstProjectLabTest.java`
with `mvn test -Dtest='academy/level1/m1_1_first_project/**'` (add `HEADED=true` in front to see the browser) and solve its `TODO`.

## Selenium + Java track

| Piece | Playwright + TypeScript | Selenium + Java |
|---|---|---|
| Test runner | Playwright Test | JUnit 5 (`@Test`) run by Maven |
| Browser | `page`, created for you | `driver` (a `ChromeDriver`), opened in `@BeforeEach` and closed in `@AfterEach` |
| Config | `playwright.config.ts` | `pom.xml` and the base class `UiTest` |
| Run one module | `npx playwright test m1.1` | `mvn test -Dtest='academy/level1/m1_1_first_project/**'` |
| See the browser | `--headed` | `HEADED=true mvn test ...` |

Selenium speaks the **WebDriver** standard, so the same test can drive Chrome, Firefox, Edge or Safari
with a different driver class. In this repo `UiTest` starts the store and Chrome for you.

## Review questions

1. What is `baseURL` for?
2. What is the difference between running in headless mode and `--headed`?
3. What does `webServer` do in the configuration?

## For the instructor

- If `npx playwright install` fails because of a corporate proxy, have the command with `HTTPS_PROXY` ready.
