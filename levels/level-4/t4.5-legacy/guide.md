# T4.5 Automation in legacy systems

## Objective

Bring automation to a system nobody wants to touch: no tests, no API, data that is
hard to prepare and fear of breaking it.

## Presentation (30 min)

- **Start from the outside:** characterization tests that pin down what the system
  does TODAY, even if it is wrong. First you protect it, then you change it.
- **Look for the seams:** where you can observe or control without changing the code. The database,
  exchange files, an internal API, the UI as a last resort.
- **Prioritization:** the flows that move the most money and change the most. A flow nobody touches does not need a test today.
- **Quick wins (first 4 weeks):**
  1. A 5-test UI smoke suite that runs every night and posts to the team's channel.
  2. A data setup script (even if it is SQL) to stop depending on data "someone created".
  3. One test for every new escaped defect.
- **Golden master:** save the full output (a report, a PDF, a JSON file) and compare it on every change.
  Useful when you do not know what is "correct", only what is "the usual".
- **Strangler pattern:** when the system is migrated in parts, the end-to-end tests are what
  guarantee the user does not notice the migration.

## Group case (60 min)

A participant describes a real legacy system. The group proposes: the first 3 seams, the 5 flows
for the smoke suite and the first metric to report.

## Deliverable template: adoption plan for a legacy system

```markdown
# Automation plan: <legacy system>
**Author:** ... · **Team that owns the system:** ... · **Date:** ...

## Current situation
Technology, how it is tested today, how long regression takes, escaped defects in the last half.

## Available seams
| Seam | What it lets you control or observe | Risk of using it |
|---|---|---|

## Prioritized flows
| Flow | Business value | Change frequency | Priority |
|---|---|---|---|

## Phases
| Phase | Duration | Deliverable | Metric |
|---|---|---|---|
| 0. Quick wins | 4 weeks | Nightly smoke suite | Defects caught before production |
| 1. Characterization | | | |
| 2. Regression | | | |

## Needs from the owning team
Access, environments, data, minimal testability changes (T4.1).

## Risks
```

**"Competent" criterion:** phase 0 was carried out and its metric was reported.
