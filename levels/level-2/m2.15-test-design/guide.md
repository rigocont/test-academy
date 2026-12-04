# M2.15 Applied test design (18 h)

## Objective

Derive tests from the acceptance criteria with formal techniques instead of improvising them.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Boundary values and equivalence partitions (review with M2.13) |
| 25 min | State transitions |
| 25 min | Decision tables |
| 20 min | From the user story to the list of tests |

## Key concepts

| Technique | When | How |
|---|---|---|
| Equivalence partitions | Ranges or groups of values that behave the same | One test per group |
| Boundary values | Ranges with a minimum and a maximum | Test just before, at and just after each boundary |
| Decision table | The result depends on combining conditions | One column per combination |
| State transitions | The object goes through states with rules | Test every valid transition and the important invalid ones |

**Order state diagram** (complete it in your PR):

```text
          pay             ship            deliver
pending ───────▶ paid ───────▶ shipped ───────▶ delivered
    │              │
    │ cancel       │ cancel
    ▼              ▼
 cancelled ◀───────┘
```

**Transition table** (fill it in before you code):

| From \ To | pending | paid | shipped | delivered | cancelled |
|---|---|---|---|---|---|
| pending | ✗ | ✓ | | | |
| paid | | | | | |
| shipped | | | | | |
| delivered | | | | | |
| cancelled | | | | | |

With 5 statuses there are 25 combinations: 5 valid and 20 invalid. With data and a loop, that is 25 tests
written only once.

## Lab (4 h + 14 h of practice)

1. Complete the diagram and the table in your PR.
2. Solve the 3 pending tests in `lab.spec.ts` by generating one test per row of your table.
3. Take a real user story from your team and deliver its list of tests with the technique used for each one.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_15_test_design/`.
Run it with `mvn test -Dtest='academy/level2/m2_15_test_design/**'` from `selenium-java/`.

Solve `TestDesignLabTest.java`. Two JUnit 5 tools generate one test per case:

- `@TestFactory` returns a list of `DynamicTest.dynamicTest("pending → paid", () -> ...)`, one per pair of the transition table.
- `@ParameterizedTest` with `@EnumSource(Status.class)` runs the deletion rule once per status.

## Review questions (Manual QE B questions from the exam)

1. How do you make sure the coverage of a feature is enough?
2. How many tests do you need for a field that accepts 1 to 10? Which ones?
