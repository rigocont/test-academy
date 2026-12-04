# M0.4 Conditionals and loops (10 h)

## Objective

Make decisions with `if` and `switch`, and repeat actions with loops. You will use them to
validate ranges and go through lists of test data.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 25 min | Comparison and logical operators, `if / else if / else` |
| 15 min | `switch` |
| 30 min | `for`, `for...of`, `while` |
| 20 min | QA case: boundary values with `if` |

## Key concepts

```ts
// Comparison: ===  !==  >  <  >=  <=      Logical: &&  ||  !
if (status >= 200 && status <= 299) {
  console.log('Success');
} else if (status === 404) {
  console.log('Not found');
} else {
  console.log('Other');
}

switch (browser) {
  case 'chromium':
    return 'Chrome';
  default:
    return 'Other';
}

for (let i = 1; i <= 3; i++) { /* i is 1, 2, 3 */ }

for (const result of ['passed', 'failed']) { /* one element at a time */ }
```

> Always use `===` (three equals signs). `==` converts types and brings surprises: `'1' == 1` is `true`.

**Boundary values:** if a valid age goes from 18 to 99, the important tests are 17, 18, 99 and 100.
The `isValidAge` exercise uses them. It is the same technique you will apply in Level 2.

## Lab (4 h)

Complete the 5 functions in `exercise.ts`. Run `npx playwright test m0.4`.

## Review questions

1. Why test 17 and 100 if they are not valid ages?
2. When is `switch` better than several `if`s?
3. What is the difference between `for` and `for...of`?

## For the instructor

- Watch for anyone who writes `age > 18` instead of `>=`: it is exactly the bug that boundary tests find. Use it as an example.
