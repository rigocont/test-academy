# T4.6 Quality beyond functional

## Objective

Know enough about performance, contract testing and security to decide what the
organization needs, and evaluate tools with a method instead of by fashion.

## Presentation (30 min)

- **Performance with k6:** scenarios in JavaScript, thresholds that make the run fail if
  the p95 goes over a limit. A ready example against the practice store: [`k6-example.js`](k6-example.js).
  ```bash
  npm run app                       # in another terminal
  k6 run levels/level-4/t4.6-beyond-functional/k6-example.js
  ```
  Types of test: *smoke* (1 user), *load* (expected load), *stress* (until it breaks), *soak* (hours).
- **Contract testing (Pact):** the consumer publishes what it expects from the API; the provider verifies in its CI
  that it meets it. It catches breaking changes before the deploy, without a shared environment. It is the next step
  after the M3.5 schemas.
- **Security:** QA covers the M3.7 tests on every PR. Dynamic scanning (OWASP ZAP), dependency
  analysis (Dependabot, `npm audit`) and pentesting belong to security; QA helps integrate them into the pipeline.
- **Accessibility:** `@axe-core/playwright` adds automatic checks to existing tests.

### Tool evaluation method

1. Write down the problem before looking at tools.
2. Define weighted criteria **before** trying anything (it keeps you from falling in love with the first one).
3. A proof of concept with the **same real case** on each candidate, with a fixed time box.
4. Include the total cost: licenses, learning curve, maintenance, exit (what happens if you drop it?).

## Group case (60 min)

Run `k6-example.js` against the store, interpret the result and change the threshold so it fails. Then
discuss: who in your organization should own the performance tests?

## Deliverable template: comparative evaluation of a tool

```markdown
# Evaluation: <problem to solve>
**Author:** ... · **Date:** ... · **Decision needed by:** <date>

## Problem
What we cannot do today and how much it costs.

## Criteria (defined before trying)
| Criterion | Weight (%) | How it is measured |
|---|---|---|

## Candidates
| Tool | Version | License and cost |
|---|---|---|

## Proof of concept
Case used, time spent per tool, repository with the code.

## Results
| Criterion | Weight | Tool A | Tool B | Tool C |
|---|---|---|---|---|
| **Weighted total** | 100 % | | | |

## Recommendation
Which one, why, and what would change the decision.

## Adoption and exit plan
```

**"Competent" criterion:** the evaluation led to a documented decision (adopt or discard).
