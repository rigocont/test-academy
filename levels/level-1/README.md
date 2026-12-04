# Level 1. Beginner

Class material for the [Level 1 curriculum](../../docs/curriculum/level-1-beginner.md).
Every lab runs against the repo's practice store (`app/`). Playwright starts it
by itself when the tests run; you do not have to open it by hand.

## How each lab works

1. Read the module's `guide.md`.
2. Open `lab.spec.ts`. Each unsolved test calls `unsolved('...')` with the instruction.
3. Delete that line, write your code and run the lab:

   ```bash
   npx playwright test m1.3            # one module
   npx playwright test m1.3 --ui       # in UI mode, to see each step
   ```

4. Hand in via pull request. `solution.spec.ts` is the instructor's reference.

## Modules

| # | Module | Guide | Lab |
|---|---|---|---|
| M1.1 | First Playwright project | [guide](m1.1-first-project/guide.md) | `lab.spec.ts` |
| M1.2 | Anatomy of a test | [guide](m1.2-anatomy-of-a-test/guide.md) | `lab.spec.ts` |
| M1.3 | Locators | [guide](m1.3-locators/guide.md) | `lab.spec.ts` |
| M1.4 | Assertions | [guide](m1.4-assertions/guide.md) | `lab.spec.ts` |
| M1.5 | Waits | [guide](m1.5-waits/guide.md) | `lab.spec.ts` |
| M1.6 | Running and reading results | [guide](m1.6-running-and-reading-results/guide.md) | Guided activity |
| M1.7 | Codegen and basic debugging | [guide](m1.7-codegen-and-debugging/guide.md) | Guided activity |
| M1.8 | Organizing tests | [guide](m1.8-organizing-tests/guide.md) | `lab.spec.ts` |
| M1.9 | First API tests | [guide](m1.9-first-api-tests/guide.md) | `lab.spec.ts` |
| M1.10 | Git in the testing workflow | [guide](m1.10-git-in-the-workflow/guide.md) | The whole level via PR |

## Final project: smoke suite

Create `levels/level-1/final-project/smoke.spec.ts` and run it with `npx playwright test smoke`. It must have:

- **10 UI tests:** login (success and 2 errors), search, category filter, add to cart, remove from cart, total, successful checkout and one checkout validation.
- **5 API tests:** product list, product by id, 404, create user and delete user.

**Requirements:** no `waitForTimeout`, user-facing locators (`getByRole`, `getByLabel`, `getByText`),
test names that say what they check, passes 5 times in a row with `--repeat-each=5` and is
handed in via PR with the HTML report attached.
