# Presenter notes: M1.2 Anatomy of a test

## Before the class

- Write the manual case "successful login" (precondition, steps, expected result) on a sheet to convert it live.
- Have the store open on the login page.

## Session script

1. **The parts (15 min).** `test` (name and function), `page` (a clean tab per test) and `expect` (the check). Without `expect` there is no test.
2. **Actions (25 min).** Show `goto`, `fill`, `click`, `check`, `selectOption` and `press` on the checkout page, which has fields, checkboxes and lists.
3. **From the manual case to the test (30 min).** Take the written case and translate it line by line. The precondition becomes Arrange, the steps become Act, the expected result becomes Assert. Run it with `--headed`.
4. **Arrange-Act-Assert (20 min).** Show a test that checks 5 things and fails on the first: you do not know whether the other 4 work. Split it into small tests.

## Common mistakes

- Names like "login test 2". The name must state the expected result.
- Assuming the second test already has the first test's session. Each test has its own context.
- Tests without `expect`: they run, they pass and they test nothing.

## Reference answers

1. So it can run in any order, in parallel or alone while debugging, without depending on others.
2. The expected result.
3. The other 4 checks do not run: you do not know whether they work and the report hides information.

## Wrap-up

Remind them of the second part of the lab: automating 3 cases they wrote in Level 0.
