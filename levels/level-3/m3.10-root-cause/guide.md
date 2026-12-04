# M3.10 Root cause analysis (10 h)

## Objective

Go from "the test failed" to "this is the cause and this is how we keep it from happening again", telling whether the
problem is in the frontend, the backend, the environment or the test itself.

## Live session (1.5 h, real case)

| Time | Topic |
|---|---|
| 20 min | Classify before investigating: test, product or environment? |
| 25 min | Tools: trace, network, console, backend logs with X-Request-Id |
| 20 min | Intermittent bugs: how to reproduce them (`--repeat-each`, slow CPU, slow network) |
| 25 min | Real case: RCA of a defect that reached production. 5 whys |

## Key concepts

| Question | If the answer is yes, look at... |
|---|---|
| Does it also fail by hand? | Product (frontend or backend) |
| Is the API response wrong? (trace > Network) | Backend |
| Does the API answer correctly but the screen does not? | Frontend |
| Does it fail only in one environment or at a certain time? | Environment or data |
| Does it pass when repeated without changing anything? | The test (flaky): M3.3 |

- **5 whys:** "the order went out with total 0" → why? the price arrived empty → why? the catalog
  renamed the field → why did we not catch it? there is no contract test → action: schema from M3.5.
- **The action of an RCA is almost never "be more careful".** It is a test, a validation, an alert or a process change.
- **Escaped defect:** besides the cause of the bug, answer why the suite did not catch it.

## Lab (3 h + 5 h of practice)

1. Complete `exercise.ts` (failure classifier). Run `npx playwright test m3.10`.
2. Try your classifier with the error messages from your last failed CI run.
3. **Deliverable:** the RCA of a real defect from your team using the [template](rca-template.md).

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level3/m3_10_root_cause/`, code in `selenium-java/src/main/java/academy/level3/m3_10_root_cause/Exercise.java`.
Run it with `mvn test -Dtest='academy/level3/m3_10_root_cause/**'` from `selenium-java/`.

Complete `Exercise.java`. The messages are real Selenium, REST Assured and JUnit failures: `NoSuchElementException`, `TimeoutException`, `Expected status code <200> but was <500>`, `expected: <3> but was: <2>`. The order of the rules matters here too: a `TimeoutException` caused by a missing element is a locator problem.

## Review questions

1. A UI test fails with a timeout waiting for a button. Give 3 possible causes in 3 different layers.
2. Why does the classifier check "network" before "assertion"?
3. What is the difference between the root cause and the trigger?
