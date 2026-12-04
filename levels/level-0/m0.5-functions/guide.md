# M0.5 Functions (10 h)

## Objective

Write functions with types, optional parameters and arrow functions. Understand that
**a Playwright test is a function**.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | What a function is and why it avoids repeated code |
| 25 min | Parameters, return values, types, default parameters |
| 15 min | Arrow functions |
| 30 min | Demo: read a Playwright test and recognize the functions it uses |

## Key concepts

```ts
// name     typed parameters           return type
function add(a: number, b: number): number {
  return a + b;
}

// Default parameter
function greet(name: string, language: string = 'en'): string {
  return language === 'es' ? `Hola, ${name}` : `Hello, ${name}`;
}

// Arrow function: the same idea, another way to write it
const double = (n: number): number => n * 2;

// A function that uses another one
function isEven(n: number): boolean { return n % 2 === 0; }
function countEven(nums: number[]): number {
  let total = 0;
  for (const n of nums) if (isEven(n)) total++;
  return total;
}
```

This is what a Playwright test looks like. Everything is a function:

```ts
test('successful login', async ({ page }) => {  // test() receives a name and an arrow function
  await page.goto('/');                        // goto() is a function of page
  await expect(page).toHaveURL(/products/);    // so are expect() and toHaveURL()
});
```

## Lab (4 h)

Complete the 5 functions in `exercise.ts`. Run `npx playwright test m0.5`.

**Selenium + Java track:** complete the methods in `academy/level0/m0_5_functions/Exercise.java`.
Run `mvn test -Dtest='academy/level0/m0_5_functions/**'`.

## Selenium + Java track

In Java every function is a **method** inside a class, with the type of each parameter and of the result:

```java
static boolean isValidEmail(String email) { return email.contains("@"); }
// Java has no default parameters: you write an overload instead
static double calculateTotal(List<Integer> prices) { return calculateTotal(prices, 0); }
// Arrow functions are lambdas
BiFunction<String, String, String> testName = (module, c) -> module + " - " + c;
```

## Review questions (Automation A question from the exam)

1. What is a function and why is it useful in automation?
2. What happens if you call `calculateTotal([100])` without a discount?
3. Rewrite `function double(n: number) { return n * 2; }` as an arrow function.

## For the instructor

- `isValidEmail` has several edge cases. Ask learners to add one more test they can think of before looking at the existing ones.
