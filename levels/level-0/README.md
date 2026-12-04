![Testing Practice · Test Automation Academy](../../assets/brand/banner.jpg)

# Level 0. Foundations

Class material for the [Level 0 curriculum](../../docs/curriculum/level-0-foundations.md).

## How each module works

1. Read the module's `guide.md` before the live session.
2. In the live session (1.5 h) the instructor explains and gives the demo.
3. In the lab you complete the `TODO`s of your track's exercise and run its tests:

   | Track | Exercise | Run the tests |
   |---|---|---|
   | Playwright + TypeScript | `playwright-ts/level-0/m0.4-.../exercise.ts` | `npx playwright test m0.4` |
   | Selenium + Java | `selenium-java/src/main/java/academy/level0/m0_4_.../Exercise.java` | `mvn test -Dtest='academy/level0/m0_4*/**'` (inside `selenium-java/`) |

   At first almost all of them fail. You are done when all of them pass.
   See [Tool tracks](../../docs/02-tracks.md) to choose one.
4. You hand in your work as a pull request (see [M0.2](m0.2-git/guide.md)).

`solution.ts` (and `selenium-java/solutions/`) is the reference solution. Try not to open it until you finish.

## Modules

| # | Module | Guide | Exercise with tests (both tracks) |
|---|---|---|---|
| M0.1 | Work environment | [guide](m0.1-environment/guide.md) | Verified installation |
| M0.2 | Git for everyday work | [guide](m0.2-git/guide.md) | First pull request |
| M0.3 | Variables and types | [guide](m0.3-variables/guide.md) | `exercise.ts` / `Exercise.java` |
| M0.4 | Conditionals and loops | [guide](m0.4-conditionals-and-loops/guide.md) | `exercise.ts` / `Exercise.java` |
| M0.5 | Functions | [guide](m0.5-functions/guide.md) | `exercise.ts` / `Exercise.java` |
| M0.6 | Arrays and objects | [guide](m0.6-arrays-and-objects/guide.md) | `exercise.ts` / `Exercise.java` |
| M0.7 | Basic classes | [guide](m0.7-classes/guide.md) | `exercise.ts` / `Cart.java` + `User.java` |
| M0.8 | Asynchrony | [guide](m0.8-async/guide.md) | `exercise.ts` / `Exercise.java` |
| M0.9 | HTTP and APIs without code | [guide](m0.9-http-and-apis/guide.md) | Document with 5 endpoints |

## Final project: test data validator

Create the folder `final-project/` in your track (`playwright-ts/level-0/final-project/` or
`selenium-java/src/main/java/academy/level0/finalproject/`) and inside it a validator
(`validator.ts` or `Validator.java`) that:

1. Reads `users.json` (a list of objects with `name`, `email` and `age`).
   Tip: `JSON.parse(readFileSync('users.json', 'utf-8'))` in TypeScript, Jackson's `ObjectMapper` in Java.
2. Validates each user: non-empty name, valid email (use your function from M0.5) and age between 18 and 99 (M0.4).
3. Prints a report to the console with how many are valid, how many are not and why.
4. Has at least 5 tests (`validator.spec.ts`, or `ValidatorTest.java` under `src/test/java`).

It is handed in as a pull request with at least 3 commits. In TypeScript run it with
`npx tsx playwright-ts/level-0/final-project/validator.ts` and its tests with `npx playwright test validator`;
in Java run its tests with `mvn test -Dtest=ValidatorTest`.
