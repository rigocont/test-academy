# M1.8 Organizing tests (8 h)

## Objective

Group tests, remove repeated setup and name tests so the suite reads like a list of requirements.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | `test.describe` and nested groups |
| 25 min | Hooks: `beforeEach`, `afterEach`, `beforeAll` and when not to use `beforeAll` |
| 20 min | Helper functions for repeated steps |
| 25 min | Academy conventions |

## Key concepts

```ts
test.describe('Checkout', () => {
  test.beforeEach(async ({ page }) => {
    // Runs before EACH test in the group. Each test is still independent.
    await logIn(page);
  });

  test('with valid data confirms the order', async ({ page }) => { /* ... */ });

  test.describe('form validations', () => {
    test('empty first name shows an error', async ({ page }) => { /* ... */ });
  });
});
```

In the report it looks like this: `Checkout › form validations › empty first name shows an error`.

**Academy conventions:**

- One file per feature (`login.spec.ts`, `cart.spec.ts`).
- The test name states the expected result.
- No data shared between tests. If a test needs something, it prepares it itself or in `beforeEach`.
- Repeated steps go in functions with clear names (`goToCheckout`, `addProduct`).
- `test.only` and `page.pause()` are never handed in.

## Lab (4 h)

Reorganize `lab.spec.ts` following the instructions in the file.

**Selenium + Java track:** reorganize `academy/level1/m1_8_organizing_tests/OrganizingLabTest.java`
following the instructions in the file.

## Selenium + Java track

| Idea | Playwright + TypeScript | JUnit 5 |
|---|---|---|
| Group tests | `test.describe('Checkout', ...)` | The test class, plus `@Nested` inner classes |
| Repeated setup | `test.beforeEach` | `@BeforeEach` (also runs before the tests of a `@Nested` class) |
| Readable name | The test title | `@DisplayName("4-digit zip code shows an error")` |
| Same test, several data sets | A loop over the data | `@ParameterizedTest` with `@CsvSource` |

## Review questions

1. What is the difference between `beforeEach` and `beforeAll`?
2. Why is it a bad idea for a test to depend on what the previous one left behind?

## For the instructor

- In Level 2 these helper functions become Page Objects and fixtures. Mention it.
