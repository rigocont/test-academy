![Testing Practice · Test Automation Academy](../../assets/brand/banner.jpg)

# Level 3. Advanced

Class material for the [Level 3 curriculum](../../docs/curriculum/level-3-advanced.md).
In this level you go from maintaining a framework to **owning the automation**: architecture,
environments, CI, stability, strategy and metrics. The live sessions are more about discussion and
design review than demos.

> **Tracks.** The concepts of this level are the same for both [tool tracks](../../docs/02-tracks.md).
> The labs below are in the **Playwright + TypeScript** track, under `playwright-ts/level-3/`.
> The **Selenium + Java** version is in `selenium-java/` under `academy/level3/` (WireMock for mocking,
> JSON Schema validation with REST Assured, Awaitility, parallel runs with JUnit 5) and its CI template is
> `selenium-java/ci/ci-template.yml`. Each class guide has a "Selenium + Java track" section.

The labs reuse the completed parts of the Level 2 framework (`getToken`, `uniqueCustomer`,
`newOrder`) and the practice store, which in this level adds:

- `POST /api/reports`: an asynchronous API (answers 202 and finishes about 1.5 s later).
- An `X-Request-Id` header on every response (`LOG_REQUESTS=1 npm run app` prints it in the log).
- An error message on the products page when the API fails (to practice mocking).

## Before you start

```bash
npm install                     # installs zod (new in this level)
npm run test:level3             # the whole level
npx playwright test m3.5 --ui   # one module in UI mode
```

The `level-3-setup` project logs in only once and saves the state in `playwright/.auth/`
(see [M3.2](m3.2-configuration-and-environments/guide.md)). It runs only before the level's tests.

## Modules

| # | Module | Hours | Guide | Lab |
|---|---|---|---|---|
| M3.1 | Framework architecture | 16 h | [guide](m3.1-architecture/guide.md) | `exercise.ts` and framework redesign |
| M3.2 | Configuration and environments | 12 h | [guide](m3.2-configuration-and-environments/guide.md) | `exercise.ts` and `lab.spec.ts` |
| M3.3 | Scale and stability | 14 h | [guide](m3.3-scale-and-stability/guide.md) | `exercise.ts` and flaky suite |
| M3.4 | CI/CD | 22 h | [guide](m3.4-ci-cd/guide.md) | [`ci-template.yml`](m3.4-ci-cd/ci-template.yml) in your repo |
| M3.5 | Advanced API | 16 h | [guide](m3.5-advanced-api/guide.md) | `schemas.ts` and `lab.spec.ts` |
| M3.6 | Mocking and virtualization | 12 h | [guide](m3.6-mocking/guide.md) | `lab.spec.ts` |
| M3.7 | Security and observability | 10 h | [guide](m3.7-security-and-observability/guide.md) | `lab.spec.ts` |
| M3.8 | Automation strategy | 18 h | [guide](m3.8-strategy/guide.md) | [strategy template](m3.8-strategy/strategy-template.md) |
| M3.9 | Effectiveness metrics | 10 h | [guide](m3.9-metrics/guide.md) | `exercise.ts` and dashboard |
| M3.10 | Root cause analysis | 10 h | [guide](m3.10-root-cause/guide.md) | `exercise.ts` and [RCA template](m3.10-root-cause/rca-template.md) |
| M3.11 | Advanced Git | 10 h | [guide](m3.11-advanced-git/guide.md) | `prepare-practice.mjs` |
| M3.12 | Visual testing (optional) | — | [guide](m3.12-visual-testing/guide.md) | In your framework |

## Peer mentoring

From the second half of the level you mentor 2 to 4 Level 1 or 2 learners (~1–2 h/week): you review
their lab PRs and meet each one for 30 minutes every 2 weeks. See [Organization](../../docs/05-organization.md).

## Level deliverables

| Module | Deliverable |
|---|---|
| M3.1 | Layer diagram of your framework and a PR with the dependencies fixed |
| M3.3 | Real suite green with `--repeat-each=10` and the before/after time |
| M3.4 | Green pipeline with a published report and a quality gate |
| M3.8 | Your team's automation strategy |
| M3.9 | Dashboard with 4 metrics over 2 weeks |
| M3.10 | RCA of a real defect |

## Final project

Design or improve the framework of a real product from your job (with the team's permission), integrate it into
CI, document the strategy (M3.8) and present before and after metrics (M3.9) in a 30-minute session.

**Rubric:**

| Criterion | Weight | "Competent" means |
|---|---|---|
| Architecture | 20 % | Clear layers, no cross dependencies, easy to add a test |
| CI/CD | 20 % | Runs on every PR, in parallel, with a report and a quality gate |
| Stability | 15 % | Flakiness < 2 % measured with repetitions |
| Strategy | 20 % | Risk-based, with justified layers |
| Metrics | 15 % | Before and after, with an actionable conclusion |
| Presentation | 10 % | Understandable for someone outside the team |
