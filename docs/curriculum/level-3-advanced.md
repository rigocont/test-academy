# Level 3. Advanced

**For whom:** QA Mid who already maintains a framework and wants to own their team's automation.
**Goal:** design scalable frameworks, integrate them into CI/CD, define strategy and measure its effectiveness.
**Guided hours:** 150 h (~25 weeks at 6 h/week) plus a project on a real system from work.
**Role at the end:** QA Sr in automation.

In this level the live sessions are more about discussion and design review than demos.

## Modules

| # | Module | Topics | Live | Lab | Hours |
|---|---|---|---|---|---|
| M3.1 | Framework architecture | Layers (tests, pages, clients, data, utilities), clean code in tests, modular design, advanced OOP (method overriding, abstract classes, generics) | Review of real architectures | Redesign the Level 2 framework | 16 h |
| M3.2 | Configuration and environments | `projects`, multiple environments (dev, qa, staging), `.env` and secrets, `storageState` for a reusable login | One framework, several environments | Run the same suite in 2 environments | 12 h |
| M3.3 | Scale and stability | Parallelism, workers, sharding, retries, test isolation, how to find and remove flakiness | Analyze a flaky suite | Cut a suite's time and remove flaky tests | 14 h |
| M3.4 | CI/CD | GitHub Actions, running on every PR, artifacts (report, trace), sharding in CI, quality gates | Live pipeline | Full pipeline for the framework | 22 h |
| M3.5 | Advanced API | Custom request builders and validators, schema validation (Zod or AJV), asynchronous APIs with `expect.poll`, contracts | Designing validators | Validate schemas across the whole API suite | 16 h |
| M3.6 | Mocking and virtualization | `page.route()`, simulating errors and latency, HAR, when to mock and when not to | Testing a UI without a backend | Error tests with simulated responses | 12 h |
| M3.7 | API security and observability | Common vulnerabilities (OWASP API Top 10 at test level), HATEOAS, distributed tracing and what to look for in the logs | How to detect a problem that does not show in the status | Add negative auth and permission tests | 10 h |
| M3.8 | Automation strategy | Test pyramid, what goes in UI, API or unit, avoiding redundant tests, prioritizing by risk | Discuss the strategy of a real product | Write their team's strategy | 18 h |
| M3.9 | Effectiveness metrics | Regression coverage, run time, flakiness rate, defects caught vs escaped | TCoE metrics | Simple dashboard with data from their suite | 10 h |
| M3.10 | Root cause analysis | Telling frontend, backend or environment apart, intermittent bugs, RCA of an escaped defect | Real case | Documented RCA of a defect | 10 h |
| M3.11 | Advanced Git | Release and hotfix branches, rebase and interactive rebase, cherry-pick, squash, revert and rollback, the index | Branching strategies | History and rollback exercises | 10 h |
| M3.12 | Visual testing (optional) | `toHaveScreenshot`, thresholds, handling differences between environments | When they are worth it | Add 5 visual tests | Optional |

## Peer mentoring

From the second half of the level, each learner mentors 2 to 4 Level 1 or 2 learners: lab PR reviews,
a 30-minute session every 2 weeks per mentee and doubts in the cohort's chat (~1–2 h/week).
See [Organization](../05-organization.md).

## Final project

**Project on a real system from work** (with the team's permission): design or improve the
automation framework of a product, integrate it into CI, document the strategy and
present before and after metrics. It is presented in a 30-minute session.

## Exit criteria

The person can, leading within their team:

- Design a scalable framework and justify its architecture.
- Integrate the suite into CI/CD with reports and quality gates.
- Run the suite in several environments and in parallel without flakiness.
- Use mocks and schema validation where they add value.
- Write and defend a risk-based automation strategy.
- Measure and report the effectiveness of the automation.
- Answer the C questions of the four areas at a "Competent" level.
