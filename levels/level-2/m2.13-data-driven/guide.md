# M2.13 Data-driven tests (14 h)

## Objective

Write a test once and run it with lots of data, from arrays or files.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Data-driven vs keyword-driven |
| 25 min | Generating tests with a loop and dynamic names |
| 25 min | Data from files (JSON, CSV) |
| 20 min | Boundary values and partitions as data tables |

## Key concepts

```ts
const cases = [
  { zip: '0660', valid: false },
  { zip: '06600', valid: true },
];

for (const { zip, valid } of cases) {
  test(`zip code ${zip} → ${valid ? 'accepts' : 'rejects'}`, async ({ orders }) => {
    const response = await orders.create(newOrder({ zip }));
    expect(response.status()).toBe(valid ? 201 : 400);
  });
}
```

Each case is an independent test in the report. `npx playwright test m2.13 --list` shows all of them.
The name must include the data: if "quantity 11 → 400" fails, you know which one without opening the report.

| Approach | What changes between cases | Example |
|---|---|---|
| **Data-driven** | The data | The same validation with 10 zip codes |
| **Keyword-driven** | The steps, described with keywords in a table | "Open login · Log in as · Add product" |

Playwright favors data-driven with code. Keyword-driven usually comes from tools
like Robot Framework, or is built with high-level functions.

## Lab (4 h + 10 h of practice)

Complete sections 2, 3 and 4 of `lab.spec.ts`: boundary values for the quantity,
partitions of the customer name and cases from `products.csv`.

## Review questions (Automation B question from the exam)

1. What is the difference between a data-driven and a keyword-driven framework?
2. Why must the data go in the test name?
