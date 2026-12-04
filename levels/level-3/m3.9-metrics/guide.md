# M3.9 Effectiveness metrics (10 h)

## Objective

Measure whether the automation is working and communicate it with a few numbers the team understands.

## Live session (1.5 h, TCoE metrics)

| Time | Topic |
|---|---|
| 20 min | The TCoE year 1 metrics and how they are calculated |
| 25 min | Playwright reporters: where to get the data |
| 25 min | Metrics that mislead (vanity metrics) |
| 20 min | A simple dashboard: what to show and to whom |

## Key concepts

| Metric | How it is calculated | What it says |
|---|---|---|
| Regression coverage | Automated regression cases / total regression cases | How much manual work is left |
| Suite time | Duration in CI (p50 and p95) | Whether feedback arrives on time |
| Flakiness rate | Flaky tests / executed tests | Whether the team can trust a red result |
| Success rate | (passed + flaky) / total | Health of the suite (not of the product) |
| Defects caught vs escaped | Bugs caught by the suite / bugs that reached production | Whether the suite tests what matters |

- **A misleading metric:** "we have 2,000 tests". It says nothing if 400 are redundant and 100 are in `fixme`.
- **Your own reporter** receives each result (`onTestEnd`) and at the end (`onEnd`) it can write a JSON file,
  send a message to Slack or upload the data to a dashboard.

```ts
// metrics-reporter.ts
import type { Reporter, TestCase, TestResult } from '@playwright/test/reporter';
import { writeFileSync } from 'node:fs';
import { MetricsReporter } from './playwright-ts/level-3/m3.9-metrics/exercise';

export default class implements Reporter {
  private metrics = new MetricsReporter();
  onTestEnd(test: TestCase, result: TestResult) { this.metrics.onTestEnd(test, result); }
  onEnd() { writeFileSync('metrics.json', JSON.stringify(this.metrics.summary(), null, 2)); }
}
// playwright.config.ts → reporter: [['list'], ['./metrics-reporter.ts']]
```

## Lab (3 h + 5 h of practice)

1. Complete `exercise.ts`. Run `npx playwright test m3.9`.
2. Connect your `MetricsReporter` to a real reporter as in the example and run `npm run test:level3`.
3. **Deliverable:** a simple dashboard (spreadsheet or HTML) with 4 metrics of your real suite over
   2 weeks, and a 3-line conclusion.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level3/m3_9_metrics/`, code in `selenium-java/src/main/java/academy/level3/m3_9_metrics/MetricsReporter.java`.
Run it with `mvn test -Dtest='academy/level3/m3_9_metrics/**'` from `selenium-java/`.

Complete `MetricsReporter.java`. To use it for real, wrap it in a JUnit Platform `TestExecutionListener` (`executionFinished` receives each test and its result) and register it in `src/test/resources/META-INF/services/org.junit.platform.launcher.TestExecutionListener`. Retries come from Surefire (`-Dsurefire.rerunFailingTestsCount=2`).

## Review questions

1. Why can `onTestEnd` arrive twice for the same test?
2. Why does the success rate say nothing about the quality of the product?
3. Which metric would you show your director and which one your team?
