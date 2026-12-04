# T4.1 Testability by design

## Objective

Influence the architecture of a system before it is built, so that it is easy to test
and defects are prevented instead of found.

## Presentation (30 min)

- **The 4 testability questions:** can I **control** the state? can I **observe** the result?
  can I **isolate** the component? can I **understand** why it failed?
- **Signs of a hard-to-test system:** no API to create data, random IDs in the UI, dates
  from the system clock, external dependencies with no way to simulate them, no logs with a correlation id.
- **What QA asks for in a design review:** data setup endpoints (only in test
  environments), `data-testid` or accessible roles, feature flags, injectable clock, published contracts (OpenAPI),
  health checks and traces.
- **Working with architects and SREs:** come with a concrete cost ("payments regression takes 2 days because
  we cannot create a paid order without going through the payment gateway").

Example in the practice store: `POST /api/reset` and `?delay=` on products are testability
hooks. `X-Request-Id` is observability. Without them, several labs would not be possible.

## Group case (60 min)

Take the design of a feature your team will build next quarter. Answer the 4
questions for each component and list what you would ask for.

## Deliverable template: testability proposal

```markdown
# Testability proposal: <system or feature>
**Author:** ... · **Reviewers:** <architect, dev lead, SRE> · **Date:** ...

## Context
What is going to be built and what stage the design is in.

## Diagnosis
| Component | Control | Observe | Isolate | Understand | Main problem |
|---|---|---|---|---|---|
| | ✅/⚠️/❌ | | | | |

## Proposals
| # | Proposed change | Problem it solves | Estimated cost | Benefit (testing hours, defects avoided) |
|---|---|---|---|---|

## What happens if it is not done
Concrete cost in regression time, risk or defects.

## Agreements
What the team accepted, who does it and when.
```

**"Competent" criterion:** at least one proposal was accepted and included in the design.
