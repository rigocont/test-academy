# Presenter notes: M0.5 Functions

## Before the class

- Have a real Level 1 test open (for example `playwright-ts/level-1/m1.2-anatomy-of-a-test/solution.spec.ts`) for the final demo.
- Review the `isValidEmail` cases in `exercise.spec.ts`.

## Session script

1. **What a function is (20 min).** Copy and paste the same total-with-discount calculation 3 times. Then turn it into a function and change the rule in one place.
2. **Parameters, return values and types (25 min).** Write `calculateTotal(prices, discount = 0)`. Call the function with and without a discount. Show the TypeScript error when passing text.
3. **Arrow functions (15 min).** The same function in both forms. Tell them that in Playwright they will mostly see arrow functions.
4. **Demo: reading a test (30 min).** Open the real test and have them point out each function: `test`, the arrow function, `goto`, `expect`, `toHaveURL`. Conclude: a test is a function that calls functions.

## Common mistakes

- Forgetting `return`: the function returns `undefined` and the test receives `undefined`.
- Declaring the wrong return type and "fixing" it with `any`.
- In `isValidEmail`, checking only that there is an `@` and forgetting the cases without a domain.

## Reference answers

1. It groups steps under a name so they can be reused; if the rule changes, it changes in one place.
2. It uses the default discount value (0) and returns 100.
3. `const double = (n: number) => n * 2;`

## Wrap-up

Before looking at the `isValidEmail` tests, ask everyone to write a case they can think of and compare them.
