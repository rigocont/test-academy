# Presenter notes: M3.1 Framework architecture

## Before the class

- Ask 2 learners to share the framework from their Project 2A to review it live.
- Have the layer diagram from the guide on the board.

## Session script

1. **The layers (20 min).** Tests, pages and clients, data and support. The rule: a layer only knows about the ones below it. Ask where a `retry` function would go and where a `createPaidOrder` would go.
2. **Review of the Level 2 framework (30 min).** Project a real framework and look for imports that break the rule (a page that imports a client, a utility that knows about a page). Ask what would hurt when adding test number 200.
3. **Patterns (30 min).** Builder for readable data (`new OrderBuilder().forCustomer('Ana').withProduct(4, 2)`), Repository for data sources, Strategy to choose the environment. For each one: what problem it solves.
4. **Generics and abstract classes (20 min).** `retry<T>` keeps the type of what it returns. An abstract class is worth it with 3 or more similar implementations; before that it is over-engineering.
5. **Clean code in tests (20 min).** Business names, one reason to fail, no `if` inside the tests.

## Common mistakes

- An 800-line `utils.ts` where everything ends up.
- Abstracting at the first repetition instead of the third.
- Using `retry` to hide flaky tests.

## Reference answers

1. Because it mixes two responsibilities: the page would change when the API changes, and the test no longer decides how it prepares its data.
2. The builder makes the intent explicit with named methods, accumulates changes step by step and validates when it builds; with an object of changes it is easy to build invalid data.
3. When it retries the action under test: if the system fails sometimes, that is a bug that needs to be reported.
4. Personal answer. Look for examples of base classes with a single use or generic configurations nobody uses.

## Wrap-up

Deliverable: the layer diagram of their framework and a PR fixing the imports that break the rule.
