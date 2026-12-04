![Testing Practice · Test Automation Academy](../../assets/brand/banner.jpg)

# Curriculum per level

Each level has its own file with objectives, modules, hours, what is covered live and what
in the lab, the final project and the exit criteria. The skills come from the
[competency matrix](../00-competency-matrix.md).

The curriculum is **tool agnostic**: modules, hours and exit criteria are the same in both
[tool tracks](../02-tracks.md) (Playwright + TypeScript and Selenium + Java). The tables name the
Playwright tools as the example; each class guide shows the Java equivalent.

| Level | File | Guided hours | Duration at 6 h/week |
|---|---|---|---|
| 0. Foundations | [level-0-foundations.md](level-0-foundations.md) | 80 h | ~14 weeks |
| 1. Beginner | [level-1-beginner.md](level-1-beginner.md) | 90 h | ~15 weeks |
| 2. Intermediate | [level-2-intermediate.md](level-2-intermediate.md) | 200 h (2A + 2B) | ~34 weeks |
| 3. Advanced | [level-3-advanced.md](level-3-advanced.md) | 150 h + real project | ~25 weeks |
| 4. Expert | [level-4-expert.md](level-4-expert.md) | Mentoring | 6 months |

Time on the bench (30 h/week), exit criteria side by side, and learner and presenter hours
(learning hours) are in [Metrics](../03-metrics.md).

## Mixed format

Each standard 6-hour week is split like this:

| Block | Hours | What happens |
|---|---|---|
| Live session | 1.5 h | Concept, live demo and questions. It is recorded. |
| Self-paced lab | 4 h | Exercises from the repo with instructions and tests that check the solution. |
| Review | 0.5 h | Pull request of the lab reviewed by the instructor or a peer. |

People on the bench follow the same blocks at about 30 h/week (about 3 modules a week). See
[Mixed schedule](../04-schedule.md) for the bench week, the timeline of each track and how to move between them.

All learner work is delivered as a pull request. That way they practice Git from
Level 0 and the instructor reviews code the way a real team does.

## Guided hours vs framework hours

The framework estimates the hours **with practice on a real project**. The guided hours here
are the ones the academy provides with sessions and labs. The difference is covered by applying what
was learned in daily work, especially in Levels 2 and 3.

## Practice application

The Level 0 and 1 labs use the **repo's practice store** (`app/`): login, products,
cart, checkout, a deliberately slow page and a REST API. That way the labs do not depend on
external sites and the data is under control. Both tracks start it on their own when the tests run.

From Level 2 on, the store can be extended or public practice sites can be added,
such as `the-internet.herokuapp.com` (dialogs, iframes, files) and `restful-booker.herokuapp.com` (API with auth).

## Decisions applied from the matrix (section 6)

1. The Git hours outside Beginner are the academy's proposal.
2. Basic API security and observability go into Level 3, so that the API C questions have curriculum.
3. Merge stays in Level 2 and rebase in Level 3.
4. Data-driven and keyword-driven are covered in Level 2.
5. In-depth performance and security remain a specialization outside this path. Level 4 gives an introduction.
