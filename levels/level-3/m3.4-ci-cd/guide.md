# M3.4 CI/CD (22 h)

## Objective

Have the suite run on its own on every PR, in parallel, with a report anyone can open and
clear rules for when it blocks a merge.

## Live session (2.5 h, live pipeline)

| Time | Topic |
|---|---|
| 20 min | Anatomy of a workflow: `on`, `jobs`, `steps`, `matrix`, `needs` |
| 30 min | Live: this repo's workflow (`.github/workflows/verify-material.yml`) |
| 30 min | Sharding in CI and merging reports with `merge-reports` |
| 20 min | Artifacts: HTML report, traces, JUnit for other tools |
| 20 min | Quality gates and branch protection: what blocks a merge |
| 30 min | Debugging a failure that only happens in CI |

## Key concepts

- **Complete template:** [`ci-template.yml`](ci-template.yml). It runs 4 shards in parallel, uploads a
  partial report per shard, and a last job merges them into a single HTML report.
- **`fail-fast: false`** to see every failure, not only the ones in the first shard that fails.
- **`if: ${{ !cancelled() }}`** to upload the report also when there are failures (which is when you need it most).
- **`concurrency` with `cancel-in-progress`** so you do not spend minutes on old commits of the same PR.
- **Report formats:** `html` for people, `json` for scripts (like the quality gate) and `junit` for
  tools like Jira/Xray or Azure DevOps.
- **Trace:** with `trace: 'retain-on-failure'` (or `'on-first-retry'`) the report includes the trace of each
  failure. Download it and open it with `npx playwright show-trace trace.zip` or at trace.playwright.dev.
- **Quality gate:** a rule that blocks the merge. Examples: 0 failed tests, flaky < 2 %,
  the smoke suite finishes in < 10 min. It is turned on in *Settings > Branches > Branch protection*
  by marking the job as *required*.
- **When to run what:**

| Trigger | What runs | Target time |
|---|---|---|
| Every PR | Smoke + tests of the changed area | < 10 min |
| Merge to main | Full regression | < 30 min |
| Nightly | Regression on every browser and environment | no limit |

## Why it fails in CI and not on my machine

| Difference | What to check |
|---|---|
| Slower CPU | Fixed waits, timeouts that are too short |
| Clean database | The test assumes data that only exists on your machine |
| Time zone and locale (UTC, en-US) | Dates and currency formats |
| No screen, different resolution | `viewport` in the config, not the size of your monitor |
| Variables and secrets | The secret does not exist or has another name |

## Lab (5 h + 12 h of practice)

1. Read this repo's workflow and explain each step out loud.
2. Copy `ci-template.yml` to your framework repo (Level 2), adjust it and make it run on every PR.
3. Write `scripts/quality-gate.mjs`: read `results.json` (the `json` reporter), take `stats.expected`,
   `stats.unexpected` and `stats.flaky`, and end with `process.exit(1)` if there are failed tests or if the flaky ones
   go over the `--max-flaky` percentage.
4. Break a test on purpose, download the trace from CI and find the failure without running anything locally.

**Deliverable:** link to the PR with the pipeline green and the HTML report published as an artifact.

## Selenium + Java track

The template is in [`selenium-java/ci/ci-template.yml`](../../../selenium-java/ci/ci-template.yml).

- `actions/setup-java` caches Maven.
- Maven has no `--shard`, so each shard of the matrix is a set of test patterns (`-Dtests.include=...`).
- `-Dsurefire.rerunFailingTestsCount=2` retries failures and reports them as flakes.
- The JUnit XML reports are published on the PR, and a quality gate counts `<flakyFailure>`.

## Review questions

1. Why does the report job use `needs` and `!cancelled()` instead of only `needs`?
2. What does your team gain with `cancel-in-progress`?
3. Which tests would you make *required* for the merge and which not?
4. A test fails only in CI at 6 p.m. What do you suspect first?
