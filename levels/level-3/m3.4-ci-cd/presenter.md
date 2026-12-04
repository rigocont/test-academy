# Presenter notes: M3.4 CI/CD

## Before the class

- Have a practice repo of yours with `ci-template.yml` already working and a recent run with a published report.
- Prepare a commit that breaks a test to cause a failure live (CI takes a few minutes: push it at the start of the session).

## Session script

1. **Anatomy of a workflow (20 min).** `on`, `jobs`, `steps`, `matrix` and `needs`, using the repo's workflow (`.github/workflows/verify-material.yml`).
2. **Live pipeline (30 min).** Walk through the Actions tab: the run, the logs of each step, the artifacts.
3. **Sharding and merged reports (30 min).** Walk through `ci-template.yml`: 4 shards with `--reporter=blob`, a final job with `merge-reports`. Explain `fail-fast: false` and `if: ${{ !cancelled() }}`.
4. **Artifacts (20 min).** Download the HTML report from CI and open the trace of a failure at trace.playwright.dev.
5. **Quality gates (20 min).** What blocks a merge: *required* checks in branch protection. Discuss which rules they would set in their team.
6. **A failure that only happens in CI (30 min).** Use the table "Why it fails in CI and not on my machine". Review the failure caused at the start without running anything locally.

## Common mistakes

- Not uploading the report when there are failures (missing `!cancelled()`).
- Secrets with a different name in CI than locally.
- Installing every browser when the suite uses only one: it takes extra minutes.

## Reference answers

1. Because `needs` only runs if all the previous jobs passed; with `!cancelled()` it runs even when there are failures, which is when the report is needed most.
2. Not spending CI minutes or making anyone wait for old commits of the same PR.
3. Required: smoke and regression of what the PR touches, fast and stable. Not required: long, nightly or extra-browser suites.
4. Environment differences: time zone, data that changes in the afternoon, load on the shared server or a scheduled job that changes data.

## Wrap-up

Deliverable: a PR with the pipeline green, the report published and the quality gate script.
