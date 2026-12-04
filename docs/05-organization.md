![Testing Practice · Test Automation Academy](../assets/brand/banner.jpg)

# Organization of the academy

The academy has two leaders who **cannot follow it full time**, so the structure is built to
delegate the day-to-day: instructors run the cohorts, and Level 3–4 learners mentor Level 1–2
learners. The leaders decide, unblock and report.

## Org chart

```mermaid
flowchart TD
    L["Academy lead<br/>Sergio Valdez"]
    D["Second in charge<br/>Rigo"]
    T1["Track owner<br/>Playwright + TypeScript"]
    T2["Track owner<br/>Selenium + Java"]
    I["Cohort instructors<br/>(one per cohort)"]
    M["Peer mentors<br/>(Level 3–4 learners)"]
    P["Learners<br/>Levels 0–2"]
    L --> D
    D --> T1
    D --> T2
    D --> I
    I --> M
    M --> P
    I --> P
```

| Role | Who | Time | Responsibilities |
|---|---|---|---|
| **Academy lead** | Sergio Valdez | ~2 h/week | Represents the academy before management and the Automation Governance Board; approves the calendar, cohorts and instructors; decides on escalations; owns the learning-hours goal. |
| **Second in charge** | Rigo | ~3 h/week | Runs operations: placement exam, cohort calendar (bench and assigned), instructor and mentor assignment, the monthly report and the material in this repo. Stands in for the lead. |
| **Track owner** (one per tool track) | A Level 3–4 person or senior instructor, to be named | ~1–2 h/week | Keeps the track's labs and solutions working (CI green), answers technical questions from instructors, reviews changes to the track. |
| **Cohort instructor** | One per cohort, to be named | ~3–4 h/week assigned, ~10–17 h/week bench ([Mixed schedule](04-schedule.md#4-presenter-load-per-track)) | Teaches the live sessions, reviews final projects, certifies the exit criteria, follows attendance. |
| **Peer mentor** | Level 3 and Level 4 learners | ~1–2 h/week | Mentors 2 to 4 learners of Levels 1–2: lab PR reviews, pairing and doubts. See below. |
| **Level 4 mentor** | TCoE Lead or Automation Architect | 45 min every 2 weeks per participant | 1:1 mentoring of Level 4 participants. |

Neither leader is needed in a normal week. The academy keeps running with instructors and mentors,
and the leaders only spend time on decisions, escalations and the monthly review.

## Peer mentoring: Levels 3–4 help Levels 1–2

| | |
|---|---|
| **Who mentors** | Every Level 3 learner (from the second half of the level) and every Level 4 participant |
| **Who is mentored** | Level 1 and Level 2 learners, 2 to 4 per mentor |
| **What they do** | Review lab PRs with comments that teach; a 30-minute session every 2 weeks per mentee; answer doubts in the cohort's chat |
| **Time** | ~1–2 h/week, which counts as presenter hours toward the learning-hours goal ([Metrics](03-metrics.md)) |
| **Support** | The cohort instructor assigns the mentees, reviews a sample of the mentor's PR comments and handles anything the mentor cannot |
| **Why** | It frees instructor time (especially in bench cohorts), and teaching is how Level 3–4 learners practice the leadership the framework asks of a Sr or Lead |

Matching: same tool track when possible, and a mentor from the same account or one close to it,
so the mentee gets help with the code they will see at work.

## How decisions flow

| Topic | Decided by | Escalates to |
|---|---|---|
| A lab, a PR or a doubt | Peer mentor | Cohort instructor |
| Attendance, exit criteria, a learner who falls behind | Cohort instructor | Rigo |
| Calendar, cohorts, instructors, changes to the material | Rigo | Sergio Valdez |
| Budget, time protected for learners, goals | Sergio Valdez | Automation Governance Board |

## Meetings (short, and async when possible)

| When | Who | What | Length |
|---|---|---|---|
| Weekly | Instructors + track owners, led by Rigo | Status per cohort, blockers, learners at risk. Can be an async update in the channel | 30 min |
| Monthly | Sergio Valdez + Rigo | Metrics (progress, learning hours), decisions, escalations; prepares the report for the Automation Governance Board | 30 min |
| Per cohort, at the end of each level | Instructor + Rigo | Certify exit criteria, retro, adjust the material | 45 min |

The monthly report uses the indicators of the [Metrics](03-metrics.md) document.
