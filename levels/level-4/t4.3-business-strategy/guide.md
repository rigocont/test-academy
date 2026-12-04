# T4.3 Business-aligned strategy

## Objective

Talk about quality in business terms: align automation with goals and dates,
make release decisions with known defects and reduce friction between QA, Dev and Product.

## Presentation (30 min)

- **From "coverage" to "business risk":** "70 % of revenue goes through checkout and it has 40 %
  regression coverage" is more convincing than "we have 1,200 tests".
- **Release decision with known defects.** QA does not approve or block on its own: it reports the risk so
  the product owner can decide. Format:

| Defect | Affected users | Workaround | Cost of waiting | Recommendation |
|---|---|---|---|---|
| Coupon does not apply on mobile | ~5 % | Use the web | Friday's campaign is lost | Release with a hotfix within 48 h |

- **QA-Dev-Product friction:** it almost always comes from different expectations. Explicit agreements:
  definition of done, who writes which tests, what blocks a merge.
- **Quality as an investment:** the cost of an escaped defect (support, refunds, hotfix hours) vs the cost of preventing it.

## Group case (60 min)

Simulation: release on Friday, 3 open defects. One participant is the PM, another the Dev Lead and another the QA Lead.
Reach a documented decision in 20 minutes. Repeat, rotating roles.

## Deliverable template: quality strategy for a product

```markdown
# Quality strategy: <product>
**Author:** ... · **Stakeholders:** <PM, Eng Manager, ...> · **Horizon:** <2 quarters>

## Business goals
What the product wants to achieve this half (from its roadmap, not from QA).

## Quality risks for those goals
| Goal | Risk | Business impact |
|---|---|---|

## What QA does for each risk
| Risk | Prevention (design, review) | Detection (automation, exploratory) | Response (monitoring, rollback) |
|---|---|---|---|

## Release policy
What blocks a release, who decides with known defects and how it is documented.

## Agreements with Dev and Product
Definition of done, owners per type of test.

## Metrics we will report to the business
3 at most, with their frequency.
```

**"Competent" criterion:** the strategy was presented to the stakeholders and defended against their questions.
