# M1.6 Running and reading results (8 h)

## Objective

Run tests with the right options and diagnose a failure from the report, the screenshot and the trace.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Command line options |
| 25 min | The HTML report: what each test includes |
| 30 min | Demo: three different failures and how to tell an app bug from a test bug |
| 15 min | How to report a bug found by an automated test |

## Key concepts

```bash
npx playwright test -g "cart"            # only tests whose name contains "cart"
npx playwright test --project=level-1    # one project
npx playwright test --headed --workers=1 # watching the browser, one at a time
npx playwright test --last-failed        # only the ones that failed last time
npm run report                           # opens the HTML report
npx playwright show-trace <path/trace.zip>
```

In this repo, when a test fails a **screenshot** and a **trace** are kept
(`playwright.config.ts`: `screenshot: 'only-on-failure'`, `trace: 'retain-on-failure'`).

| What the error says | It is usually |
|---|---|
| `Timeout ... waiting for getByRole(...)` | The locator does not find the element: the text changed, it did not load or the locator is wrong |
| `Expected: "2"  Received: "1"` | The app did something different from what was expected: a possible bug, or the test assumed wrong |
| `strict mode violation: ... resolved to 2 elements` | The locator found more than one element: it needs to be more specific |

## Guided activity (4 h)

1. Copy the M1.2 solution to a branch and break the app on purpose in 3 ways, one at a time:
   - In `app/public/index.html` change the text of the "Log in" button to "Sign on".
   - Change the message "This user is locked".
   - In `app/server.mjs` change the price of the Thermal mug.
2. Run the tests, open the report and for each failure write in your PR:
   which test failed, what the error says, what the screenshot and trace show, and whether it is an app bug or a test bug.
3. Write a bug report for the price failure as if it were real.

**Selenium + Java track:** do the same activity with Maven: run one module, one test
(`-Dtest='LocatorsLabTest#byIdSearchForAProduct'`) and one level (`-Plevel1`), and read the
report in `selenium-java/target/surefire-reports/`.

## Selenium + Java track

| Task | Playwright + TypeScript | Selenium + Java |
|---|---|---|
| Run everything | `npx playwright test` | `mvn test` |
| One level | `--project=level-1` | `mvn test -Plevel1` |
| One test | `-g "name"` | `mvn test -Dtest='LocatorsLabTest#byIdSearchForAProduct'` |
| Report | HTML report with trace | Surefire reports in `target/surefire-reports/` (text and XML, read by CI) |
| Screenshots on failure | Built in | You add them (`TakesScreenshot`); Level 2 builds it into the framework |

Read a JUnit failure from the top: the assertion message, then the first line of the stack trace that is in your test.

## Review questions

1. What information does the trace have that the screenshot does not?
2. What does "strict mode violation" mean?
3. What must a bug report found by an automated test include?

## For the instructor

- Revert the changes to the app at the end of the session. Ask them to do it on a separate branch.
