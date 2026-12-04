# M2.6 Exceptions and debugging (14 h)

## Objective

Find the cause of a failure with the Trace Viewer and classify it, instead of fixing by trial and error.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Reading a Playwright error from top to bottom |
| 30 min | Trace Viewer: actions, before and after snapshots, network, console |
| 20 min | `try/catch`, custom errors and assertion messages |
| 20 min | Classifying failures: test, data, synchronization, environment or bug |

## Key concepts

```bash
npx playwright test m2.6                                   # the config keeps a trace on failure
npx playwright show-trace test-results/<folder>/trace.zip
npx playwright test m2.6 -g "2." --debug                   # step by step
```

| Classification | Signs | What you do |
|---|---|---|
| Test error | Ambiguous locator, misspelled expected value, wrong frame | You fix the test |
| Data | Passes alone but fails in parallel; depends on what another test left behind | You isolate the data |
| Synchronization | Fails sometimes; the trace shows the action happened too early | You wait for the right state |
| Environment | Fails in one environment and not in another; network errors or 500s | You report it to whoever runs the environment |
| App bug | The app does something different from what the requirements say | You report the bug with the trace attached |

**Custom errors with context:**

```ts
if (index === -1) throw new Error(`The table has no "${column}" column`);
expect(response.status(), await response.text()).toBe(201);   // the body shows up if it fails
```

## Lab (4 h + 10 h of practice)

The 5 tests in `lab.spec.ts` fail. For each one write in your PR what the error says,
what you saw in the trace, the cause and its classification. Then fix it.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_6_debugging/`.
Run it with `mvn test -Dtest='academy/level2/m2_6_debugging/**'` from `selenium-java/`.

`DebuggingLabTest.java` has 5 failing tests, each with a different Java exception: `IndexOutOfBoundsException`, `TimeoutException`, `StaleElementReferenceException`, `UnhandledAlertException` and `NoSuchElementException`.

- Read the exception's class first. It already tells you the kind of problem.
- `HEADED=true` shows the browser. In IntelliJ, put a breakpoint on the failing line and use "Debug test". While it is paused, evaluate `driver.getPageSource()` or `driver.findElements(...)`.

## Review questions

1. What does the trace show you that the screenshot does not?
2. Why does Playwright cancel a `confirm` if you do not handle it?
3. (Manual QE question C) How do you tell whether a defect is frontend, backend or environment?
