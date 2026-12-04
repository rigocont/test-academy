# M2.16 Severity, priority and coverage (12 h)

## Objective

Decide what to automate, measure whether coverage is enough, and report defects with the right severity and priority.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Severity vs priority, with real cases |
| 25 min | Coverage matrix: requirements against tests |
| 25 min | What to automate and what not to |
| 20 min | Presenting coverage to your team |

## Key concepts

| | Severity | Priority |
|---|---|---|
| What it measures | The technical impact of the defect | How urgent it is to fix |
| Who sets it | QA | Product or business, with QA |
| High / low example | Checkout fails with zip codes that start with 0 (high severity) but almost nobody uses them this month (medium priority) | The logo on the home page is misspelled (low severity, high priority because of brand image) |

**What to automate first:**

| Automate | Do not automate (or leave for later) |
|---|---|
| Critical business flows (login, purchase) | What changes every week |
| What repeats in every regression | What is tested only once |
| Checks with lots of data | What needs human judgment (visual design, usability) |
| What is easy to prepare through the API | What depends on external systems with no test environment |

## Coverage matrix template

| Requirement or criterion | Risk | Manual tests | Automated tests (file › test) | Layer (UI/API) | Covered? |
|---|---|---|---|---|---|
| A new order is pending | High | | m2.15 › example | API | ✓ |
| Valid status transitions | High | | m2.15 › valid transitions (5) | API | ✓ |
| The user sees the updated status | Medium | | m2.14 › a status change... | UI | ✓ |
| ... | | | | | |

## Lab (4 h + 8 h of practice)

Fill in the matrix for the whole orders module of the store, using the tests you wrote
in Level 2. Mark the gaps and prioritize which ones you would cover first and why.

## Project 2B

Add an API layer to the Project 2A framework: the orders client, data-driven tests
of the validations, the 25 status transitions and at least 5 tests that combine API and UI.
Deliver the coverage matrix of the orders module and a report of a real or simulated defect
with justified severity and priority.

## Review questions (Manual QE B questions from the exam)

1. Explain the difference between severity and priority with an example.
2. How do you know the coverage of a feature is enough?
3. Describe a situation where a bug slipped past you. What test would have caught it?
