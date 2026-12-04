![Testing Practice · Test Automation Academy](../assets/brand/banner.jpg)

# Metrics: time, exit criteria and learning hours

This document answers four questions for each level: how long it takes, how we know a person
finished it, how many hours the learners invest and how many hours the presenters invest.
Both learner and presenter hours count toward the company's **learning-hours** goal.

All the figures are the same for both [tool tracks](02-tracks.md). They are estimates; they are
adjusted with the data from the first cohort.

## 1. Time per level

| Level | Guided hours per learner | At 6 h/week (assigned to an account) | At 30 h/week (on the bench) |
|---|---|---|---|
| 0. Foundations | 80 h | ~14 weeks | ~3 weeks |
| 1. Beginner | 90 h | ~15 weeks | ~3 weeks |
| 2. Intermediate | 200 h (2A + 2B) | ~34 weeks | ~7 weeks |
| 3. Advanced | 150 h + project on a real system | ~25 weeks + project | ~5 weeks + project |
| 4. Expert | ~67 h (see section 3) | 6 months | 6 months |
| **Full path (0 to 4)** | **~587 h** | **~88 weeks + 6 months** | **~18 weeks + 6 months** |

- Weeks = guided hours ÷ hours per week, rounded up.
- Level 4 does not get shorter on the bench: it is one workshop a month and mentoring every two weeks,
  and the impact project needs time to show results on a real team.
- The Level 3 project runs on a real system from work, so its length depends on the team.

## 2. Exit criteria per level

A level is passed when the person meets **all** its criteria. The instructor records the evidence
when the level ends; Level 4 is assessed by the mentor and the Automation Governance Board.

| Level | Final project (reviewed via PR) | The person can... | Placement exam check |
|---|---|---|---|
| 0. Foundations | **Test data validator** with at least 5 tests, delivered in a PR with 3 or more commits | Write and run code with functions, loops and conditionals; explain asynchrony; clone, commit and open a PR; read an API response | Git and API **A** questions at "Competent" |
| 1. Beginner | **Smoke suite**: 10 UI + 5 API tests, no fixed waits, passes 5 runs in a row | Turn a manual case into a readable test; choose a robust locator; fix a flaky wait; tell an app bug from a test bug; write an API test | Automation and API **A** questions at "Competent" |
| 2. Intermediate | **2A:** POM framework with fixtures and 20+ tests. **2B:** API layer with typed clients and data-driven tests | Build and maintain a framework; debug with traces; automate dialogs, tabs, iframes and files; design tests with formal techniques; resolve simple merge conflicts | **B** questions of the four areas at "Competent" |
| 3. Advanced | **Project on a real system:** framework or improvement running in the team's CI, with before and after metrics | Justify a framework architecture; set up CI/CD with quality gates; run in parallel and in several environments without flakiness; use mocks and schemas; defend a risk-based strategy; measure effectiveness | **C** questions of the four areas at "Competent" |
| 4. Expert | **Impact project** that moves a TCoE metric, presented to the Automation Governance Board | Define a standard or shared asset another team adopts; defend a business-aligned quality strategy; mentor another learner | **D** questions of the four areas at "Competent" |

"Competent" uses the placement exam scale: at least 2 of the 3 questions of each area answered at that level.
The details are in each level's curriculum (section "Exit criteria").

## 3. Learner hours

| Level | Per learner | What it includes | Per cohort of 10 |
|---|---|---|---|
| 0 | 80 h | Live sessions, self-paced labs, PR reviews, final project | 800 h |
| 1 | 90 h | Same | 900 h |
| 2 | 200 h | Same, blocks 2A and 2B | 2,000 h |
| 3 | 150 h | Same. The project on a real system is extra and counts as work time | 1,500 h |
| 4 | ~67 h | 6 workshops × 3 h = 18 h; 12 mentoring sessions × 45 min = 9 h; impact project ~40 h | ~670 h |
| **Full path** | **~587 h** | | **~5,870 h** |

## 4. Presenter hours

A presenter (instructor, mentor or Level 3–4 learner who teaches) invests time in four things.
The estimate is **per cohort of 10 learners**:

| Activity | How it is estimated |
|---|---|
| Live sessions | The live session hours of the class guides in `levels/` |
| Preparation | 1 h for each hour of live session |
| Lab reviews | 15 min per learner per module with a lab or activity (the PR review) |
| Final project review | 1 h per learner |
| Mentoring (Level 4 only) | 12 sessions × 45 min per learner |

| Level | Live sessions | Preparation | Lab reviews | Project review | Mentoring | **Total per cohort** |
|---|---|---|---|---|---|---|
| 0 | 13.5 h (9 modules) | 13.5 h | 22.5 h | 10 h | – | **~60 h** |
| 1 | 15 h (10 modules) | 15 h | 25 h | 10 h | – | **~65 h** |
| 2 | 24 h (17 modules) | 24 h | 42.5 h | 10 h | – | **~101 h** |
| 3 | 21 h (12 modules) | 21 h | 30 h | 10 h | – | **~82 h** |
| 4 | 18 h (6 workshops) | 18 h | – | 10 h | 90 h | **~136 h** |
| **All levels** | **91.5 h** | **91.5 h** | **120 h** | **50 h** | **90 h** | **~443 h** |

- The second time a presenter teaches a class, preparation drops to about half.
- At 6 h/week this is about 3 to 4 h per week per cohort, in line with the executive presentation.
  On the bench (30 h/week) the same hours are concentrated in fewer weeks.
- A smaller or larger cohort changes the reviews and mentoring proportionally; live sessions and preparation stay the same.

## 5. Learning hours toward the company goal

| Per cohort of 10 learners | Learner hours | Presenter hours | **Learning hours** |
|---|---|---|---|
| Level 0 | 800 h | 60 h | **~860 h** |
| Level 1 | 900 h | 65 h | **~965 h** |
| Level 2 | 2,000 h | 101 h | **~2,101 h** |
| Level 3 | 1,500 h | 82 h | **~1,582 h** |
| Level 4 | 670 h | 136 h | **~806 h** |
| **One cohort per level** | **5,870 h** | **443 h** | **~6,300 h** |

How to record them: each learner logs the hours of their level (attendance to live sessions plus labs
delivered via PR); each presenter logs live sessions, preparation, reviews and mentoring. The monthly
report to the Automation Governance Board shows both totals against the goal.
