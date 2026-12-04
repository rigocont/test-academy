# Automation strategy: <product>

**Author:** <name> · **Team:** <team> · **Date:** <date> · **Next review:** <date + 3 months>

## 1. Context

- What the product does and who uses it (2 or 3 lines).
- Release frequency and how it is tested today.
- The main problem this strategy solves (e.g. "manual regression takes 3 days").

## 2. Measurable goals

| Metric | Today | Goal in 3 months | Goal in 6 months |
|---|---|---|---|
| Automated regression coverage | | | |
| Suite time in CI | | | |
| Flakiness rate | | | < 2 % |
| Defects escaped to production per release | | | |

## 3. Risk matrix

| Flow or module | Impact (1-5) | Likelihood of failing (1-5) | Risk | Priority |
|---|---|---|---|---|
| | | | | |

## 4. What is tested at each layer

| Layer | What it covers | Who writes it | When it runs |
|---|---|---|---|
| Unit / component | | Devs | Every commit |
| API | | QA | Every PR |
| UI E2E | Only critical flows: | QA | Every PR (smoke) and nightly (full) |
| Manual / exploratory | | QA | Every release |

## 5. What is NOT automated and why

-

## 6. Tools and environments

- Framework, language, repository.
- Environments where it runs and test data (how it is created and cleaned up).
- CI: triggers and quality gates.

## 7. Strategy risks and mitigation

| Risk | Mitigation |
|---|---|
| | |

## 8. Phased plan

| Phase | Scope | Date |
|---|---|---|
| 1 | | |
| 2 | | |
