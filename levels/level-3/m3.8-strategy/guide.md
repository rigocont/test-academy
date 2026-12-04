# M3.8 Automation strategy (18 h)

## Objective

Decide what gets automated, at which layer and in what order, based on risk, and defend it in
writing to your team.

## Live session (2.5 h, discussing the strategy of a real product)

| Time | Topic |
|---|---|
| 25 min | Test pyramid (and trophy): cost, speed and confidence per layer |
| 30 min | What goes in unit, API, component and UI. Examples from the store |
| 30 min | Prioritizing by risk: impact × likelihood |
| 20 min | Redundant tests: how to find them and when to delete |
| 45 min | As a group: the strategy of a real product from one of the learners |

## Key concepts

```text
        UI E2E        few, slow: only critical end-to-end flows
      ───────────
     API / service    most of the business rules
   ─────────────────
  unit / component    fast, written by devs; QA reviews what they cover
```

- **One rule, one layer.** "The zip code must have 5 digits" is tested in the API with all its variants
  (data-driven) and in the UI only once, to confirm the error is shown.
- **Risk = impact × likelihood.** Payment (impact 5) that changed this sprint (likelihood 4) goes before
  the footer (1 × 1).
- **Redundant test:** two tests that would always fail together for the same cause. Keep the cheaper one.
- **What is NOT automated:** exploratory testing, usability, flows that change every week, things that
  are tested only once.
- **The strategy is a living document**: it is reviewed every quarter with the M3.9 metrics.

## Lab (5 h + 11 h of practice)

1. As a group, classify the flows of the practice store (login, products, cart, checkout, orders,
   reports) with the risk matrix and decide the layer of each test.
2. **Deliverable:** YOUR team's automation strategy using the [template](strategy-template.md).
   4 pages at most. It is reviewed in the next session with another learner acting as the "stakeholder".

## Review questions

1. Why is a suite with 80 % UI tests fragile even if all of them pass?
2. Your PM asks to "automate everything". What do you answer?
3. How do you detect that two tests are redundant?
