# M3.3 Scale and stability (14 h)

## Objective

Cut the suite's run time with parallelism and sharding, and find and remove flaky tests
instead of hiding them with retries.

## Live session (2 h, analysis of a flaky suite)

| Time | Topic |
|---|---|
| 20 min | Workers, `fullyParallel`, `test.describe.configure({ mode })` |
| 20 min | Sharding: `--shard=1/4` and how to split by duration |
| 40 min | Live: run a suite with `--repeat-each=10 --workers=8` and classify each failure |
| 20 min | The 5 most common causes of flakiness and their fix |
| 20 min | Retry and quarantine policy |

## Key concepts

| Cause of flakiness | Symptom | Fix |
|---|---|---|
| Shared data | Passes alone, fails in parallel | Each test creates its data with a unique name |
| Fixed waits | Fails on the slow CI | Web-first assertions (`toHaveCount`, `toBeVisible`) |
| List order | "Passes almost always" | Search by content, not by position |
| Race with the initial load | Fails 1 in 20 times | Wait for the initial state before interacting |
| Dependency between tests | Fails if you change the order | Each test prepares its own state |

```bash
npx playwright test --repeat-each=10 --workers=8   # hunt flaky tests before pushing
npx playwright test --shard=2/4                    # in CI, one machine per shard
npx playwright test --last-failed                  # only what failed
```

- **`retries` is a safety net, not a fix.** A test that passes on the retry shows up as `flaky`
  in the report: treat it as a bug.
- **Quarantine:** a flaky test is marked with `test.fixme()` and a ticket with an owner and a date. Never more than 2 weeks.
- **Flakiness rate** = flaky tests / tests with data. The TCoE goal is < 2 %.
- `test.step()` makes the report readable: it says in which business step a long test failed.

## Lab (4 h + 8 h of practice)

1. Complete `exercise.ts` (shard splitting and flaky classification). `npx playwright test m3.3`.
2. Solve `lab.spec.ts`: each test comes with its flaky version commented out. Your version must pass with
   `npx playwright test m3.3 --repeat-each=5 --workers=4`.
3. **In your real suite:** run it with `--repeat-each=10`, classify each failure with the table above and
   fix the 3 most frequent ones. Measure the time before and after turning on `fullyParallel`.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level3/m3_3_scale_and_stability/`, code in `selenium-java/src/main/java/academy/level3/m3_3_scale_and_stability/Exercise.java`.
Run it with `mvn test -Dtest='academy/level3/m3_3_scale_and_stability/**'` from `selenium-java/`.

`Exercise.java` (shards and flakiness) and `StabilityLabTest.java`. Your lab must pass repeated (`@RepeatedTest(5)`) and in parallel:

```bash
mvn test -Dtest='academy/level3/m3_3_scale_and_stability/StabilityLabTest' \
  -Djunit.jupiter.execution.parallel.enabled=true -Djunit.jupiter.execution.parallel.mode.default=concurrent
```

`Steps.step("pay order", () -> ...)` (in `academy/framework/support`) is the Java version of `test.step()`. For many browsers at once, Selenium Grid runs the browsers on other machines: you swap `ChromeDriver` for `RemoteWebDriver`.

## Review questions

1. Why is `count()` dangerous in an assertion and `toHaveCount()` is not?
2. What happens to a test that uses `test.describe.configure({ mode: 'serial' })` when the first one fails?
3. Your suite takes 40 min on 1 machine. How many shards would you use and how do you decide?
4. When IS it fine to retry?
