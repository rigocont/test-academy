# Level 2. Intermediate

**For whom:** QA Jr who already writes basic tests with Playwright or Selenium.
**Goal:** design, maintain and debug tests independently, with organized and reusable code.
**Guided hours:** 200 h in two blocks (~34 weeks at 6 h/week).
**Role at the end:** QA Mid in automation.

It is the longest level in the framework (160–240 h of automation plus 120–160 h of API),
so it is split into two blocks that can be taken separately.

## Block 2A. Maintainable test code (100 h)

| # | Module | Topics | Live | Lab | Hours |
|---|---|---|---|---|---|
| M2.1 | OOP applied to tests | Classes, encapsulation, inheritance vs composition, access modifiers, `readonly` | Why tests also need design | Refactor a repetitive suite | 12 h |
| M2.2 | Page Object Model | Page Objects, reusable components (header, modal), what goes in the PO and what in the test | Build a PO live | Move the Level 1 smoke suite to POM | 18 h |
| M2.3 | Fixtures | `test.extend`, fixtures that deliver Page Objects, setup and teardown | Fixtures vs `beforeEach` | Create fixtures for the main pages | 10 h |
| M2.4 | Advanced locators and strategy | Locators in tables and lists, `filter({ has })`, `nth`, shadow DOM, agreeing on `data-testid` with development | How to ask the dev team for testability | Automate a dynamic table | 10 h |
| M2.5 | Synchronization and tricky cases | Dialogs (`page.on('dialog')`), popups and new tabs, iframes, file downloads and uploads, waiting for network responses | Demo of each case | Lab with `the-internet.herokuapp.com` | 14 h |
| M2.6 | Exceptions and debugging | `try/catch`, custom errors, Trace Viewer, `--debug`, reading stack traces, classifying failures | Debug a real failure step by step | Solve 5 failures with only the trace | 14 h |
| M2.7 | Collections and data | Arrays of objects, `Map`, `Set`, reading JSON and CSV, generating data (e.g. faker) | Test data without duplicating code | Prepare data for block 2B | 8 h |
| M2.8 | Reading and refactoring other people's code | Code smells in tests, naming, duplication, PR review | Review a PR live | Review and improve a teammate's PR | 8 h |
| M2.9 | Git in a team | Branches, `switch`, `merge`, simple conflicts, PR with review | Cause and resolve a conflict | Resolve conflicts on a shared branch | 6 h |

**Project 2A:** a POM framework with fixtures for a practice app, with at least 20
UI tests, no duplication and reviewed by a teammate.

## Block 2B. API and data-driven tests (100 h)

| # | Module | Topics | Live | Lab | Hours |
|---|---|---|---|---|---|
| M2.10 | REST in depth | Idempotency, safe methods, common headers, authentication (token, cookie), pagination | What to check beyond the status | Document and test an API with auth | 12 h |
| M2.11 | `APIRequestContext` | `request.newContext`, `baseURL`, default headers, assertions on body, headers and status | Demo with `restful-booker` | Full CRUD suite | 16 h |
| M2.12 | Reusable API utilities | API clients per resource, typing responses with interfaces, helpers | Design an API client | Build clients for 2 resources | 14 h |
| M2.13 | Data-driven tests | Parametrizing with arrays and files, generating tests in a loop, dynamic test names | Data-driven vs keyword-driven | Boundary value and partition tests with data | 14 h |
| M2.14 | UI + API together | Create data through the API and check it through the UI, clean up data at the end, intercepting responses | Why it is faster and more stable | Rewrite slow UI tests with API setup | 14 h |
| M2.15 | Applied test design | Boundary values, equivalence partitions, decision tables, state transitions, acceptance criteria, basic risk | From the user story to the list of tests | Design and automate the tests of a story | 18 h |
| M2.16 | Severity, priority and coverage | Severity vs priority, how to know whether coverage is enough, what not to automate | Real cases | Coverage matrix of a feature | 12 h |

**Project 2B:** add to the 2A framework an API layer with typed clients, data-driven
tests and at least 5 tests that combine API and UI.

## Exit criteria

The person can, independently:

- Build and maintain a POM framework with fixtures.
- Debug a failure with the Trace Viewer and explain the cause.
- Automate tricky cases: dialogs, tabs, iframes and files.
- Write reusable, data-driven API tests.
- Design tests with formal techniques from acceptance criteria.
- Work on a shared branch and resolve simple conflicts.
- Answer the B questions of the four areas at a "Competent" level.
