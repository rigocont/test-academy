# T4.2 Internal automation platforms

## Objective

Turn what works in one team into an asset other teams adopt without copy and paste:
packages, templates and versioning.

## Presentation (30 min)

- **What is shared and what is not:** share what is generic (login, base API clients, reporters, data
  utilities, CI configuration). Do not share a product's page objects.
- **Ways to share:**

| Form | When | Cost to maintain |
|---|---|---|
| Repo template (`create-<something>` or repo template) | Starting new projects | Low: copied once |
| Internal npm package (`@tcoe/playwright-base`) | Code that must be updated everywhere | Medium: versioning and releases |
| Reusable GitHub Actions workflow (`workflow_call`) | Identical pipelines in several repos | Low |
| Documentation and guides | Practices, not code | Low |

- **Semantic versioning:** `MAJOR.MINOR.PATCH`. A change that breaks users bumps MAJOR and comes with a migration guide.
- **Adoption:** an asset with no users is a cost. Start with a pilot team, measure, and then offer it.
- **Package example:**

```text
@tcoe/playwright-base/
├── src/fixtures.ts        extended test with user, token and API client
├── src/ApiClient.ts       base class (like the Level 2 one)
├── src/reporters/         metrics reporter (M3.9)
├── src/config.ts          defineBaseConfig({ environments }) with loadEnvironment (M3.2)
├── CHANGELOG.md
└── package.json           "peerDependencies": { "@playwright/test": "^1.50.0" }
```

## Group case (60 min)

Compare the frameworks of 2 or 3 of the participants' teams. What do they have in common? What could be
extracted into a package? What could not?

## Deliverable template: design of a shared asset

```markdown
# Shared asset: <name>
**Author:** ... · **Pilot teams:** ... · **Date:** ...

## Problem
What is repeated today across teams and how much it costs (hours, inconsistencies, bugs).

## Proposal
Form (package, template, reusable workflow) and why that one.

## Scope of version 1.0
Includes: ...   Does not include: ...

## Public API
What users import. Usage example in 10 lines.

## Versioning and releases
Who publishes, how often, how breaking changes are announced.

## Adoption plan
| Phase | Teams | Success metric | Date |
|---|---|---|---|

## Owners and support
Who maintains it, where changes are requested, response time.
```

**"Competent" criterion:** a pilot team uses it in its CI.
