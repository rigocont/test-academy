![Testing Practice · Test Automation Academy](../../assets/brand/banner.jpg)

# Level 2. Intermediate

Class material for the [Level 2 curriculum](../../docs/curriculum/level-2-intermediate.md).
In this level you build a real **automation framework** in `framework/` and use it
in every lab. When you finish, you have a project you can take to your team.

> **Tracks.** The concepts of this level are the same for both [tool tracks](../../docs/02-tracks.md).
> The framework and labs below are in the **Playwright + TypeScript** track, under `playwright-ts/level-2/`
> (so `framework/` is `playwright-ts/level-2/framework/`). The **Selenium + Java** version is in
> `selenium-java/`: the framework lives in `src/test/java/academy/framework/` (Page Objects with WebDriver,
> a JUnit 5 extension in place of fixtures, REST Assured clients) and the labs in `academy/level2/`.
> Each class guide has a "Selenium + Java track" section; see also [`selenium-java/README.md`](../../selenium-java/README.md).

```text
framework/
├── support.ts              unsolved() and constants
├── components/
│   └── Header.ts           ✅ complete: use it as an example
├── pages/
│   ├── BasePage.ts         ✅ complete: base class of every page
│   ├── LoginPage.ts        ✏️ M2.2
│   ├── ProductsPage.ts     ✏️ M2.2
│   ├── CartPage.ts         ✏️ M2.2
│   ├── CheckoutPage.ts     ✏️ M2.2
│   └── OrdersPage.ts       ✏️ M2.4
├── clients/
│   ├── types.ts            ✅ API types
│   ├── ApiClient.ts        ✅ base class and getToken()
│   └── OrdersClient.ts     ✏️ M2.12
├── data/
│   ├── generators.ts       ✅ uniqueCustomer() and newOrder()
│   └── products.csv        test data
└── fixtures.ts             ✏️ M2.3 and M2.14
```

The `*.solution.ts` files are the instructor's reference.

## Lab types

| File | What you do |
|---|---|
| `lab.spec.ts` with `unsolved()` | You write the tests |
| Complete `lab.spec.ts` | The tests are already there: you complete the framework until they pass |
| `exercise.ts` | You complete the code; `exercise.spec.ts` checks it |

```bash
npm run test:level2              # the whole level
npx playwright test m2.4 --ui    # one module in UI mode
```

## The data rule

Tests run in parallel against the same server. **No test changes data
that another test may use.** Each test creates its own orders with `uniqueCustomer()` and searches only
for that customer. If a test needs a "paid" order, it creates it and pays it itself.

## Modules

### Block 2A. Maintainable test code

| # | Module | Guide | Lab |
|---|---|---|---|
| M2.1 | OOP applied to tests | [guide](m2.1-applied-oop/guide.md) | `exercise.ts` |
| M2.2 | Page Object Model | [guide](m2.2-page-object-model/guide.md) | Complete `framework/pages/` |
| M2.3 | Fixtures | [guide](m2.3-fixtures/guide.md) | Complete `framework/fixtures.ts` |
| M2.4 | Advanced locators and strategy | [guide](m2.4-advanced-locators/guide.md) | Complete `OrdersPage.ts` |
| M2.5 | Synchronization and tricky cases | [guide](m2.5-tricky-cases/guide.md) | `lab.spec.ts` |
| M2.6 | Exceptions and debugging | [guide](m2.6-debugging/guide.md) | 5 broken tests |
| M2.7 | Collections and data | [guide](m2.7-collections-and-data/guide.md) | `exercise.ts` |
| M2.8 | Reading and refactoring other people's code | [guide](m2.8-refactoring/guide.md) | Refactor `lab.spec.ts` |
| M2.9 | Git in a team | [guide](m2.9-git-in-a-team/guide.md) | Guided conflict |

**Project 2A:** see the [M2.9 guide](m2.9-git-in-a-team/guide.md#project-2a).

### Block 2B. API and data-driven tests

| # | Module | Guide | Lab |
|---|---|---|---|
| M2.10 | REST in depth | [guide](m2.10-rest-in-depth/guide.md) | `lab.spec.ts` |
| M2.11 | APIRequestContext | [guide](m2.11-api-request-context/guide.md) | `lab.spec.ts` |
| M2.12 | Reusable API utilities | [guide](m2.12-api-clients/guide.md) | Complete `OrdersClient.ts` |
| M2.13 | Data-driven tests | [guide](m2.13-data-driven/guide.md) | `lab.spec.ts` |
| M2.14 | UI + API together | [guide](m2.14-ui-and-api/guide.md) | Complete the `ordersPage` fixture |
| M2.15 | Applied test design | [guide](m2.15-test-design/guide.md) | `lab.spec.ts` |
| M2.16 | Severity, priority and coverage | [guide](m2.16-severity-and-coverage/guide.md) | Coverage matrix |

**Project 2B:** see the [M2.16 guide](m2.16-severity-and-coverage/guide.md#project-2b).
