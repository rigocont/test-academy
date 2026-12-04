# Presenter notes: M3.8 Automation strategy

## Before the class

- Ask a learner to bring a real product from their job (with permission) for the group exercise.
- Print or share the strategy template.

## Session script

1. **Pyramid and trophy (25 min).** Cost, speed and confidence per layer. Show an "ice cream cone" suite (almost all UI) and ask how long it takes and how often it breaks.
2. **What goes in each layer (30 min).** With the store: "the zip code must have 5 digits" goes in the API with all the variants and only once in the UI. "The user can buy" goes in the UI end to end.
3. **Prioritizing by risk (30 min).** Impact × likelihood. Fill in the risk matrix of the store's flows together.
4. **Redundant tests (20 min).** Two tests that always fail together for the same cause: keep the cheaper one. When it is healthy to delete tests.
5. **Strategy of a real product (45 min).** The learner presents their product in 5 minutes and the group builds the strategy with the template. At the end: what would they NOT automate?

## Common mistakes

- Strategies that only list tools.
- Goals with no number ("improve coverage").
- 20-page documents nobody reads. 4 pages at most.

## Reference answers

1. Because UI tests are slow, depend on many pieces and fail for reasons unrelated to what they test; the cost of maintaining them grows faster than their value.
2. That automating everything costs more than it saves; propose prioritizing by risk, showing the cost of each layer and measuring with agreed metrics.
3. If they always fail together for the same cause, or if one fully covers what the other checks at a cheaper layer.

## Wrap-up

Deliverable: their team's strategy with the template, 4 pages at most. It is reviewed in the next session with another learner as the stakeholder.
