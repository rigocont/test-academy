# Presenter notes: M3.9 Effectiveness metrics

## Before the class

- Prepare an example dashboard (spreadsheet) with 2 weeks of data from a suite.
- Have the example reporter from the guide (`metrics-reporter.ts`) ready to run.

## Session script

1. **TCoE metrics (20 min).** Regression coverage, suite time (p50 and p95), flakiness rate and defects caught vs escaped. For each one: how it is calculated and what decision it allows.
2. **Reporters (25 min).** `onBegin`, `onTestEnd`, `onEnd`. Show that `onTestEnd` arrives once per attempt: a retried test arrives twice. Connect the reporter and run `npm run test:level3`.
3. **Metrics that mislead (25 min).** "We have 2,000 tests", "98 % success", "90 % code coverage". For each one, the group looks for how it could be true while quality is still bad.
4. **A simple dashboard (20 min).** What to show to whom: the team sees flakiness and times; leadership sees escaped defects and regression time.

## Common mistakes

- Counting attempts instead of tests.
- Showing 15 metrics: nobody decides anything.
- Using metrics to compare people.

## Reference answers

1. Because Playwright calls the reporter for each attempt; with `retries`, a test that fails and passes on the retry arrives twice.
2. Because it measures whether the tests pass, not whether they test what matters: a suite that checks nothing has 100 % success.
3. To leadership: escaped defects and regression time (business impact). To the team: flakiness and suite time (what they can improve this week).

## Wrap-up

Deliverable: a dashboard with 4 metrics of their real suite over 2 weeks and a 3-line conclusion.
