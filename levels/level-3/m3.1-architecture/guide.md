# M3.1 Framework architecture (16 h)

## Objective

Design a layered framework and use advanced OOP patterns (builder, generics, abstract
classes) so it grows without turning into a monolith of utilities.

## Live session (2 h, design review)

| Time | Topic |
|---|---|
| 20 min | The layers: tests → pages and clients → data → utilities. What knows about what |
| 30 min | Group review of the Level 2 framework: what hurts when adding test number 200 |
| 30 min | Patterns: Builder for data, Repository for data sources, Strategy for environments |
| 20 min | Generics and abstract classes: when they help and when they are over-engineering |
| 20 min | Clean code in tests: business names, one reason to fail, no conditional logic |

## Key concepts

```text
tests/            ← speak in business language: "create paid order"
  │
  ├── pages/      ← what the UI looks like (locators, actions)
  ├── clients/    ← how to talk to the API
  │
  ├── data/       ← builders and generators: WHAT data the test uses
  └── support/    ← utilities with no business knowledge (retry, wait, logs)
```

- **Dependency rule:** a layer only knows about the ones below it. A page never imports a test;
  `support/` knows neither pages nor clients.
- **Builder:** `new OrderBuilder().forCustomer('Ana').withProduct(4, 2).build()` reads like
  the intent of the test and has valid default values. You change only what matters.
- **Generics:** `retry<T>(fn)` keeps the type of what `fn` returns. Without generics you end up with `any`.
- **Abstract class:** defines the "skeleton" and leaves a single method to the subclass (`validate`). Use it when
  there are 3 or more similar implementations, not before.
- **Overriding:** a subclass can change a method of the base class (`override`) and call the original
  version with `super.method()`.

## Lab (4 h + 10 h of practice)

1. Complete `exercise.ts` (Builder, `retry<T>` and `Repository<T>`). Run `npx playwright test m3.1`.
2. **Redesign:** draw the layer diagram of your Level 2 framework. Mark every import that breaks the
   dependency rule and fix it. Deliver the diagram and the PR.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level3/m3_1_architecture/`, code in `selenium-java/src/main/java/academy/level3/m3_1_architecture/`.
Run it with `mvn test -Dtest='academy/level3/m3_1_architecture/**'` from `selenium-java/`.

Complete `OrderBuilder`, `Retry`, `Repository` and `UsersRepository`.

- The builder returns `this` from each method. `build()` returns records and an unmodifiable list, so later changes to the builder do not touch an order that was already built.
- `retry` is generic: `<T> T retry(Callable<T> action, int attempts)`.
- `Repository<T extends HasId>` is a bounded generic: it only accepts types that have an `id()`.

## Review questions

1. Why should a page not import an API client?
2. What problem does the builder solve that `newOrder({ ... })` does not?
3. When does a `retry` in the framework hide a real bug?
4. Give an example of a premature abstraction you have seen.
