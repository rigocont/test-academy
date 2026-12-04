# T4.4 Standards and governance

## Objective

Define automation and API standards that teams follow because they help them, and
enforce them with tools (branch protection, CODEOWNERS, linters) instead of manual reviews.

## Presentation (30 min)

- **A good standard is short, justified and verifiable by a machine.** "Tests do not use
  `waitForTimeout`" is verified with ESLint (`playwright/no-wait-for-timeout`); "tests are readable" is not.
- **Governance layers on GitHub:**

| Tool | What for |
|---|---|
| Branch protection / rulesets | Mandatory PR, required checks, no direct push to `main` |
| `CODEOWNERS` | The TCoE reviews changes in `framework/` or in the CI config |
| PR template | Checklist: did you add tests? did you run `--repeat-each`? |
| Linters (`eslint-plugin-playwright`) | Code standards verified in CI |
| Team permissions | Who can change secrets and workflows |

- **API standards for testing:** published contract (OpenAPI), errors shaped as `{ error }`, correlation
  ids, consistent pagination, correct status codes (201, 204, 409).
- **Traceability:** each test links to a requirement or risk (`test('...', { tag: '@payments', annotation: { type: 'issue', description: 'JIRA-123' } })`).
- **Exceptions:** every standard has a process to request an exception, with an expiration date.

```text
# .github/CODEOWNERS
/framework/          @org/tcoe-automation
/playwright.config.ts @org/tcoe-automation
/.github/workflows/  @org/tcoe-automation @org/devops
```

## Group case (60 min)

Each participant brings 3 problems they saw in test PRs last month. As a group, decide which ones
are solved with a standard, which with a tool and which with training.

## Deliverable template: standards proposal for the TCoE

```markdown
# Automation standard v<version>
**Author:** ... · **Approved by:** Automation Governance Board · **Date:** ...

## Scope
Repos and teams it applies to.

## Rules
| # | Rule | Why | How it is verified (linter, check, CODEOWNERS, review) | Level (mandatory / recommended) |
|---|---|---|---|---|

## Required repository configuration
Branch protection, required checks, CODEOWNERS, PR template.

## Exception process
How it is requested, who approves, expiration.

## Adoption plan
Which repos first, how compliance is measured.

## Change history
| Version | Change | Date |
|---|---|---|
```

**"Competent" criterion:** at least 3 rules are verified automatically in a real repo.
