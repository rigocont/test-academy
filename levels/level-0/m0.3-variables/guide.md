# M0.3 Variables and types (8 h)

## Objective

Store data in variables with the right type and build text with template strings.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | `let` vs `const` |
| 30 min | Basic types and why TypeScript warns you before running |
| 20 min | Template strings |
| 20 min | Demo: the exercise's first `TODO` and how to read a failing test |

## Key concepts

```ts
const user = 'standard';     // const: does not change. Use it by default.
let attempts = 0;            // let: when the value does change.
attempts = attempts + 1;

// Basic types
const name: string = 'Ana';
const price: number = 1299;       // integers and decimals are both number
const active: boolean = true;
let coupon: string | undefined;   // no value yet

// TypeScript warns you BEFORE running:
// const total: number = '100';   ← Error: string is not number

// Template strings: backticks and ${ }
const url = `http://localhost:${3000}/products.html`;
const greeting = `Hello, ${name}. Total: ${price * 2}`;
```

**How to read a failing test:**

```text
Expected: "standard"
Received: ""
```

*Expected* is what the test expects; *Received* is what your code produced.

## Lab (4 h)

Complete `exercise.ts` and run `npx playwright test m0.3` until the 6 tests pass.

**Extra challenge:** add a variable `browsers` to `exercise.ts` with the type `string[]`
and the values `chromium`, `firefox` and `webkit`. What error does TypeScript give if you add a number?

## Review questions

1. When would you use `let` instead of `const`?
2. What is the advantage of TypeScript flagging an error before you run the test?
3. Write a template string that builds the message "Test 3 of 10".

## For the instructor

- Show in VS Code how the red underline appears before anything runs.
- If someone uses regular quotes instead of backticks, `${}` does not work: it is the most common mistake.
