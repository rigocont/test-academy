# Presenter notes: M2.13 Data-driven tests

## Before the class

- Have the `readCsv` from M2.7 working and `framework/data/products.csv` open.
- Prepare a keyword-driven example (a Robot Framework step table or a list of actions) to compare.

## Session script

1. **Data-driven vs keyword-driven (20 min).** In data-driven the data changes and the steps stay the same; in keyword-driven, the steps are described with keywords. Show both examples.
2. **Generating tests with a loop (25 min).** Write the zip code loop from the guide and run `npx playwright test m2.13 --list`. Each case is a test in the report.
3. **Data from files (25 min).** Generate one test per row of `products.csv`. Break a price in the CSV and show that the test name says which one failed.
4. **Boundaries and partitions as tables (20 min).** The quantity accepts 1 to 10: cases 0, 1, 10 and 11. The customer name: empty, 1 character, 2, 50, 51.

## Common mistakes

- Test names without the data: "case 3 fails" tells you nothing.
- Two cases with the same name: Playwright flags them as duplicates.
- Reading the file inside the test instead of when the module loads (the tests cannot be generated).

## Reference answers

1. Data-driven separates the data from the logic: the same test runs with lots of data. Keyword-driven splits the steps into reusable keywords combined in a table, sometimes by people who do not code.
2. To know which case failed by reading only the report or the CI notification.

## Wrap-up

They complete sections 2, 3 and 4 of the lab: quantity boundary values, name partitions and the CSV cases.
