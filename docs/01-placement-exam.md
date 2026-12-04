![Testing Practice · Test Automation Academy](../assets/brand/banner.jpg)

# Placement exam

The exam uses questions A to D from `assesment.docx` to decide which level of the
academy each person starts in. It is not an exam to move up a level: it only places people.

The questions are kept in their original language (English), as they appear in the source document.

## 1. How the letters relate to the levels

| Letter | Level it shows | Role |
|---|---|---|
| None passed | 0. No Exposure | Starts in Level 0 |
| A | 1. Beginner | Jr |
| B | 2. Intermediate | Mid |
| C | 3. Advanced | Sr |
| D | 4. Expert | Lead / Principal |

## 2. How it is scored

Each answer is scored with the scale the document already has:

- **Basic:** knows the concept but cannot apply it or explain it with an example.
- **Competent:** explains it well and gives a real or practical example.
- **Advanced:** besides explaining it, compares alternatives, mentions risks or says when it does not apply.

**Rule per area.** A person has a level in an area when they answer at least
**2 of 3 questions as Competent or better** in that letter **and** in every previous letter.
The evaluator goes from A to D and stops at the first letter that is not passed.

**Total score.** The levels of the four areas are added up (0 to 4 each, 0 to 16 in total)
and the framework's table is used:

| Total score | Classification |
|---|---|
| 0–4 | Junior |
| 5–9 | Mid-level |
| 10–13 | Senior |
| 14–16 | Lead / Principal |

## 3. How the entry level is decided

1. **The Automation area decides the entry level.** The person starts in the level
   after the one they showed, as the table below shows.
2. **The other areas generate reinforcements.** If API, Git or manual QE come out below the
   entry level, the person takes the modules of those areas from the previous levels
   as reinforcement labs, without repeating the whole level.
3. **An "Advanced" in the three questions of a letter** allows skipping to the next level if
   the instructor confirms it with a short practical lab.

| Level shown in Automation | Entry level |
|---|---|
| 0 (did not pass A) | Level 0 if they do not program. Level 1 if they already program in some language. |
| 1 (passed A) | Level 2 |
| 2 (passed B) | Level 3 |
| 3 (passed C) | Level 4 |
| 4 (passed D) | Mentor or instructor of the academy |

> The question "do they already program in some language?" separates Level 0 from Level 1 because the
> automation A questions do not assess programming in depth.

## 4. Questions per area and level

### Automation

| Letter / Level | Question | Topic in the matrix |
|---|---|---|
| A / 1 | What is a function and why is it useful in automation? | Level 0: functions |
| A / 1 | How do you locate elements on a webpage (ID, XPath, CSS selector)? | Level 1: locators |
| A / 1 | How do you wait for elements to load before interacting? | Level 1: waits |
| B / 2 | What is Page Object Model (POM)? | Level 2: POM |
| B / 2 | What is the difference between data-driven and keyword-driven frameworks? | Level 2: parametrization |
| B / 2 | How do you handle asynchronous behavior in UI automation? | Level 2: synchronization |
| C / 3 | How do you design your framework to support multiple environments and configurations? | Level 3: multiple environments |
| C / 3 | Explain function overriding | Level 3: advanced OOP |
| C / 3 | How do you prevent over-testing or redundant test coverage? | Level 3: automation strategy |
| D / 4 | How do you align automation strategy with business goals and delivery timelines? | Level 4: aligning with the business |
| D / 4 | What metrics do you use for reporting automation effectiveness? | Level 3–4: measuring effectiveness |
| D / 4 | How do you introduce automation into a legacy system with poor testability? | Level 4: system testability |

### REST API

| Letter / Level | Question | Topic in the matrix |
|---|---|---|
| A / 1 | What are the most common HTTP methods used in REST APIs? | Level 0: HTTP methods |
| A / 1 | What does a GET request do? | Level 0: HTTP methods |
| A / 1 | What is a status code? Can you name some common ones? | Level 0: status codes |
| B / 2 | What does it mean for an HTTP method to be idempotent? | Level 2 |
| B / 2 | What are headers, and why are they important in API requests? | Level 0–2: headers |
| B / 2 | How do you validate an API response beyond just checking status codes? | Level 2: assertions on body and headers |
| C / 3 | What is HATEOAS, and when is it practically useful? | Not in the framework (see point 2 of the matrix) |
| C / 3 | What are common API vulnerabilities? | Level 4 in the framework (security) |
| C / 3 | What is distributed tracing, and why is it critical in modern APIs? | Not in the framework |
| D / 4 | How do you design a comprehensive API test strategy for a new product? | Level 3–4: coverage strategy |
| D / 4 | How do you manage test data for API testing in shared environments? | Level 3: test data |
| D / 4 | How do you test APIs that depend on multiple downstream services? | Level 3: mocking and virtualization |

### Git

| Letter / Level | Question | Topic in the matrix |
|---|---|---|
| A / 1 | What is a branch in Git, and why is it used? | Level 0–2: branches |
| A / 1 | What is the purpose of git clone? | Level 0: basic commands |
| A / 1 | What does git status show? | Level 0: basic commands |
| B / 2 | What is the difference between merge and rebase? | Level 2 (merge) and 3 (rebase) |
| B / 2 | What happens if you try to git push and your branch is behind the remote? | Level 2: teamwork |
| B / 2 | What is a force push (git push --force)? | Level 2–3 |
| C / 3 | What is the Git index? | Level 3 |
| C / 3 | Explain interactive rebase | Level 3: rebase |
| C / 3 | What are cherry-picking and squashing? | Level 3: cherry-pick, squash |
| D / 4 | How do you design and enforce pull request (PR) standards? | Level 4: PR policies |
| D / 4 | What policies do you implement to ensure high-quality commits and traceability? | Level 4: Git standards |
| D / 4 | How do you manage access control and permissions in Git repositories? | Level 4: governance and permissions |

### Manual QE

| Letter / Level | Question | Topic in the matrix |
|---|---|---|
| A / 1 | What is the difference between a test case and a test scenario? | Level 0: test documentation |
| A / 1 | What information should a good bug report include? | Level 0: defect life cycle |
| A / 1 | What types of testing have you heard of, and when would you use them? | Level 0: types of testing |
| B / 2 | Explain the difference between severity and priority, with an example. | Level 2 |
| B / 2 | How do you ensure your test coverage is sufficient for a feature? | Level 2: design techniques |
| B / 2 | Describe a situation where you missed a bug. | Level 2: exploratory and risk |
| C / 3 | How do you determine whether a defect is caused by frontend, backend, or environment issues? | Level 3 |
| C / 3 | A production defect wasn't caught in QA. How do you perform root cause analysis? | Level 3: risk and mitigation |
| C / 3 | You found an intermittent bug that cannot be consistently reproduced. How do you proceed? | Level 3 |
| D / 4 | How do you handle situations where business pushes for release despite known defects? | Level 4: aligning quality with the business |
| D / 4 | What strategies do you use to reduce friction between QA, Dev, and Product teams? | Level 4: influence |
| D / 4 | How do you handle intermittent production bugs with limited data? | Level 4 |

## 5. Result sheet (template)

| Area | A | B | C | D | Area level |
|---|---|---|---|---|---|
| Automation | | | | | |
| REST API | | | | | |
| Git | | | | | |
| Manual QE | | | | | |
| **Total (0–16)** | | | | | |

- **Classification:** Junior / Mid / Senior / Lead
- **Do they already program?:** Yes / No
- **Entry level:**
- **Reinforcements assigned:**
