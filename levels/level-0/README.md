# Level 0. Foundations

Class material for the [Level 0 curriculum](../../docs/curriculum/level-0-foundations.md).

## How each module works

1. Read the module's `guide.md` before the live session.
2. In the live session (1.5 h) the instructor explains and gives the demo.
3. In the lab you open `exercise.ts`, complete the `TODO`s and run the tests:

   ```bash
   npx playwright test m0.4
   ```

   At first almost all of them fail. You are done when all of them pass.
4. You hand in your work as a pull request (see [M0.2](m0.2-git/guide.md)).

`solution.ts` is the reference solution. Try not to open it until you finish.

## Modules

| # | Module | Guide | Exercise with tests |
|---|---|---|---|
| M0.1 | Work environment | [guide](m0.1-environment/guide.md) | Verified installation |
| M0.2 | Git for everyday work | [guide](m0.2-git/guide.md) | First pull request |
| M0.3 | Variables and types | [guide](m0.3-variables/guide.md) | `exercise.ts` |
| M0.4 | Conditionals and loops | [guide](m0.4-conditionals-and-loops/guide.md) | `exercise.ts` |
| M0.5 | Functions | [guide](m0.5-functions/guide.md) | `exercise.ts` |
| M0.6 | Arrays and objects | [guide](m0.6-arrays-and-objects/guide.md) | `exercise.ts` |
| M0.7 | Basic classes | [guide](m0.7-classes/guide.md) | `exercise.ts` |
| M0.8 | Asynchrony | [guide](m0.8-async/guide.md) | `exercise.ts` |
| M0.9 | HTTP and APIs without code | [guide](m0.9-http-and-apis/guide.md) | Document with 5 endpoints |

## Final project: test data validator

Create the folder `levels/level-0/final-project/` and inside it a file `validator.ts` that:

1. Reads `users.json` (a list of objects with `name`, `email` and `age`).
   Tip: `JSON.parse(readFileSync('users.json', 'utf-8'))`.
2. Validates each user: non-empty name, valid email (use your function from M0.5) and age between 18 and 99 (M0.4).
3. Prints a report to the console with how many are valid, how many are not and why.
4. Has at least 5 tests in `validator.spec.ts`.

It is handed in as a pull request with at least 3 commits. Run it with `npx tsx levels/level-0/final-project/validator.ts`
and its tests with `npx playwright test validator`.
