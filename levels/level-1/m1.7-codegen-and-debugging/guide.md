# M1.7 Recording and basic debugging (8 h)

## Objective

Use the code generator to explore and the Inspector to debug, knowing when recorded code is not usable as is.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 25 min | `codegen` demo with the store |
| 25 min | Cleaning up recorded code: what to remove, what to change |
| 25 min | `--debug` and the Inspector: stepping through |
| 15 min | When codegen helps and when it does not |

## Key concepts

```bash
npm run app                                     # in one terminal
npx playwright codegen http://localhost:3000    # in another
npx playwright test m1.2 --debug                # debug step by step
```

Inside a test, `await page.pause();` stops execution and opens the Inspector.
Delete it before handing in.

**What to review in recorded code:**

| Codegen generates | Change it to |
|---|---|
| Clicks that are not needed (for example, clicking a field before `fill`) | Remove them |
| No assertions | Add the checks for the expected result |
| Long locators or locators with `nth()` | Locators by role and name, with `filter` |
| One giant test | Several short, independent tests |
| Repeated hard-coded data | Variables or functions |

Codegen is for **discovering locators and exploring** a new screen. It is not for
handing in tests without reviewing them.

## Guided activity (4 h)

1. Record the full flow with codegen: login, add 2 products, go to the cart, checkout.
2. Save the recorded code as is in `recorded.spec.ts` on your branch.
3. Create `clean.spec.ts` with the same flow, applying the table above.
4. Put a `page.pause()` in the middle, run it with `--headed` and step through the rest with the Inspector.
5. In the PR explain 3 changes you made and why.

**Selenium + Java track:** record the same flow with **Selenium IDE** (browser extension) and
export it to Java JUnit. Compare the locators it chose with the ones you would write. Then put a breakpoint in a
lab and run it in debug mode from IntelliJ with `HEADED=true`.

## Selenium + Java track

| Task | Playwright + TypeScript | Selenium + Java |
|---|---|---|
| Record a flow | `npx playwright codegen` | Selenium IDE, exported to Java JUnit |
| Step through a test | Inspector (`--debug`), UI mode | Breakpoints in IntelliJ, test run in debug mode |
| See the browser | `--headed` | `HEADED=true` |
| What happened after a failure | Trace viewer | The stack trace, plus screenshots and logs you add yourself |

As with codegen, the recording is a starting point: rewrite its locators (it often picks fragile XPath) and add the waits.

## Review questions

1. Why is codegen output not handed in as is?
2. What is the difference between `--debug` and `page.pause()`?

## For the instructor

- Compare two clean versions from different learners live: it is a good code review exercise.
