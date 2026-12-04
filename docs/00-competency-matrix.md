![Testing Practice · Test Automation Academy](../assets/brand/banner.jpg)

# Competency matrix per level

This matrix is the basis of the whole academy. It takes the areas, skills and hours from the
**QA Experience Assessment Framework** and assigns them to the academy's five levels.
Each skill appears in the level where it is first taught and considered
mastered.

- **Tools:** tool agnostic. The skills are the same for every tool; there are two exercise tracks,
  Playwright + TypeScript and Selenium + Java (see [Tool tracks](02-tracks.md)). The "In TypeScript / Playwright"
  column gives the Playwright track as the example; the Java equivalents are in the tracks document.
- **Format:** mixed. Short live sessions for concepts and demos, self-paced labs for practice.
- **Placement:** the placement exam ([01-placement-exam.md](01-placement-exam.md)) decides which level each person starts in.

## 1. Levels

The scale is the same as the framework's (0 to 4). For the academy, each level is a course
that takes the person **up to** that competency.

| Level | Name (framework) | What it means | Typical role when finished |
|---|---|---|---|
| 0 | No Exposure → Foundations | Only theoretical knowledge. The course gives the minimum programming and tools to be able to automate. | Manual QA ready to start automating |
| 1 | Beginner | Automates with guidance and supervision. | QA Jr |
| 2 | Intermediate | Works independently on standard tasks. | QA Mid |
| 3 | Advanced | Solves complex scenarios and optimizes processes. | QA Sr |
| 4 | Expert | Leads, mentors and defines standards. | Lead / Principal |

> **Proposed interpretation.** The framework puts basic programming (variables, loops,
> functions) inside *Automation Beginner*. In the academy we split it into **Level 0**
> so that Level 1 is dedicated to test automation from day one. If you prefer to merge them,
> Level 0 becomes an initial module of Level 1.

## 2. Areas

The framework evaluates four areas. The academy revolves around **Automation**, and the
other three are taught as supporting modules within each level.

| Area | Role in the academy |
|---|---|
| Automation (UI) | Main axis |
| REST API Testing | Secondary axis: Playwright `request` or REST Assured, depending on the track |
| Git / Version control | Supporting module |
| Manual testing / QE | Cross-cutting foundation (test design, strategy) |

## 3. Matrix per level

### Level 0. Foundations (no exposure → ready to automate)

**Goal:** not to become a developer, only what is needed to write automated tests.

| Area | Skills | In TypeScript / Playwright | Estimated hours |
|---|---|---|---|
| Programming | Variables, data types, conditionals, loops, functions, arrays and objects, basic OOP concepts (classes, properties, methods) | `let`/`const`, basic types, `if`/`switch`, `for`/`for...of`, functions and arrow functions, classes, `async`/`await` (introduction) | 40–50 h |
| Environment | Terminal, Node.js, npm, VS Code, running a script | `node`, `npm init`, `npx`, `tsc`, Playwright extension for VS Code | 5–8 h |
| Git | Local vs remote repository, repo structure, basic commands | `git clone`, `status`, `add`, `commit`, `push`, `pull` | 10–20 h |
| REST API | HTTP methods, request vs response, status codes, headers, query params, body, JSON | Explore public APIs with the browser or an HTTP client, read JSON | 15–20 h |
| Manual QE | STLC, testing principles, types of testing, black box, defect life cycle, test documentation | Write test cases that are later automated in Level 1 | Prerequisite (40–80 h if they do not have it) |

**Level 0 total:** ~70–100 h (not counting manual QE).

### Level 1. Beginner (automation fundamentals)

**Goal:** write and run basic automated tests with guidance.

| Area | Skills | In TypeScript / Playwright | Estimated hours |
|---|---|---|---|
| Automation | Understanding locators, writing basic tests, assertions and validations, handling waits, running scripts | `npm init playwright`, `test()`, `expect()`, `getByRole`/`getByText`/`getByTestId`, CSS and XPath, auto-waiting, web-first assertions, `npx playwright test`, UI mode, HTML report, codegen | 60–80 h |
| REST API | Basic calls and validation of status and JSON | `request.get/post`, `expect(response).toBeOK()`, reading `response.json()` | 15–20 h |
| Git | Safe daily use on their own branch | `.gitignore`, small commits, simple branches | Included |
| Manual QE | Turning test cases into automated tests | Level 0 cases → Playwright specs | Included |

**Level 1 total:** ~75–100 h.

### Level 2. Intermediate (independent on standard tasks)

**Goal:** go from running tests to designing and maintaining them without supervision.

| Area | Skills | In TypeScript / Playwright | Estimated hours |
|---|---|---|---|
| Automation | Applied OOP, exception handling, collections, reading and refactoring code, debugging failures, solid locator strategies, Page Object Model, synchronization, popups and dialogs | Page Object classes, `try/catch`, `Map`/`Set`/arrays, Trace Viewer, `--debug`, `page.on('dialog')`, iframes, multiple tabs, `test.describe`, hooks (`beforeEach`), basic fixtures | 160–240 h |
| REST API | Using REST libraries, assertions on body, headers and status, data-driven tests, parametrization, reusable utilities | `APIRequestContext`, tests parametrized with data arrays, API helpers, combining API + UI (create data through the API, check through the UI) | 120–160 h |
| Git | Teamwork: branches, merge, identifying and resolving simple conflicts | `branch`, `switch`, `merge`, pull requests, resolving conflicts | 10–15 h |
| Manual QE | Design techniques: boundary values, equivalence partitions, decision tables, state transitions, acceptance criteria analysis, exploratory, basic risk | Choosing what to automate and with what data | 120–160 h (in parallel) |

**Level 2 total:** ~290–415 h of automation and API. It is the longest level, so it is best split into two blocks (2A UI + POM, 2B API + data).

### Level 3. Advanced (complex scenarios and frameworks)

**Goal:** own the quality of the automation at scale and lead technically within the team.

| Area | Skills | In TypeScript / Playwright | Estimated hours |
|---|---|---|---|
| Automation | Designing automation strategies, measuring their effectiveness, clean code in tests, advanced OOP and modular design, frameworks, CI/CD, multiple environments | Custom fixtures, `playwright.config.ts` with `projects` and environments, `.env`, parallelism and sharding, retries and flakiness handling, tagging, GitHub Actions, reports, visual testing | 300+ h |
| REST API | API coverage strategy, custom request builders and validators, asynchronous APIs, mocking and virtualization, tests in pipelines | Schema validation (e.g. Zod/AJV), `page.route()` for mocks, polling with `expect.poll`, reusable authentication (`storageState`) | 200+ h |
| Git | Release and hotfix branches, long-lived vs short-lived branches, complex conflicts, rollback strategies | `rebase`, `cherry-pick`, `revert`, squash | 15–20 h |
| Manual QE | Defining test strategies, assessing and mitigating risks, influencing quality decisions | Test pyramid, what goes in UI vs API vs unit | 200+ h (experience) |

**Level 3 total:** 500+ h, much of it with experience on a real project.

### Level 4. Expert (strategy and architecture)

**Goal:** define and scale quality engineering at the organization or platform level.

| Area | Skills | In TypeScript / Playwright | Estimated hours |
|---|---|---|---|
| Automation | Influencing system design so it is testable, detecting systemic risks early, working with architects and platform teams, designing internal automation platforms, solving scalability | Shared framework as an npm package, templates, metrics and dashboards, quality gates, automation in legacy systems | Experience-based |
| REST API | Enterprise API testing standards, aligning with the business, evaluating tools, measuring quality and effectiveness, performance and security | Contract testing, introduction to performance (e.g. k6) and API security | Experience-based |
| Git | Git standards across teams, repo governance and permissions, PR, review and approval policies | Branch protection, CODEOWNERS, PR templates, commit conventions | Experience-based |
| Manual QE | Quality standards across teams, tool selection, aligning quality with business goals, preventing defects from the design, working with architects and SREs | Aligned with the TCoE goals | Experience-based |

Level 4 works better as a **mentoring and projects program** than as a course: workshops,
architecture reviews and building the TCoE's shared assets
(framework, templates, metrics).

## 4. Hours summary

| Level | Hours (automation + API + Git) | Suggested duration at 6 h/week |
|---|---|---|
| 0 | 70–100 h | 3–4 months |
| 1 | 75–100 h | 3–4 months |
| 2 | 290–415 h | 12–16 months (split into 2A and 2B) |
| 3 | 500+ h | Ongoing program with a real project |
| 4 | Experience | Mentoring |

The hours come from the framework and include practice on a real project. In the academy, the
live sessions cover a small part. The rest is labs and applied work. Step 2
(detailed curriculum) sets the hours of each module.

## 5. Relationship with the TCoE

The academy covers the **Training Services** of the TCoE charter (learning paths, workshops,
certifications, coaching) and supports the year 1 capability goal: 80 % of engineers
trained and 50 % certified in the framework. Levels 3 and 4 develop the
*Automation Consultants* and *Quality Champions* that the charter leaves as TBD.

## 6. Points to review

I found these differences between the documents. It is best to decide them before step 2.

1. **Git and hours.** The framework only gives hours for Git Beginner (10–20 h). The ones for the other levels are my proposal.
2. **Level C API questions.** HATEOAS, vulnerabilities and distributed tracing do not appear in the framework's API Advanced skills. I propose adding "basic API security" and "observability" to Level 3, or moving those questions to level D.
3. **Level B Git questions.** Merge vs rebase and force push are topics the matrix puts in Level 3 (rebase) and Level 2 (merge). I propose keeping rebase in Level 3 and changing that B question.
4. **Data-driven vs keyword-driven.** It is in the automation B questions, but not in the framework's skills. The matrix covers it in Level 2 (parametrization).
5. **Performance and security.** The framework puts them in API Expert. If you want them as their own path, it would be a separate specialization.
