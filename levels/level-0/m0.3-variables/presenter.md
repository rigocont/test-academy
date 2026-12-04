# Presenter notes: M0.3 Variables and types

## Before the class

- Open `playwright-ts/level-0/m0.3-variables/exercise.ts` in VS Code (or `Exercise.java` in IntelliJ for the Java track) with the terminal ready.
- Run `npx playwright test m0.3` once to see the 6 failures the learners will see.

## Session script

1. **`let` vs `const` (20 min).** Simple rule: `const` by default, `let` only if the value changes. Show that reassigning a `const` gives an error in the editor before running.
2. **Basic types (30 min).** Type `const total: number = '100'` and let them see the red underline. That is the value of TypeScript: the error shows up while you type, not at 3 a.m. in CI.
3. **Template strings (20 min).** Build a URL with `${port}` and a message "Test 3 of 10". Make the mistake on purpose with single quotes so they see it is not replaced.
4. **Demo of the first TODO (20 min).** Run the test, read *Expected* and *Received* out loud, solve the first TODO and run again until it is green.

## Common mistakes

- Regular quotes instead of backticks: `${}` shows up literally in the text.
- Confusing `=` (assign) with `===` (compare), which they will see in M0.4.
- Deleting the type to "remove the error" instead of fixing the value.

## Reference answers

1. When the value changes during execution: an attempt counter, a running total.
2. The error appears while writing the code, not after running a 20-minute suite.
3. `` `Test ${current} of ${total}` ``.

## Wrap-up

Remind them to hand in via pull request (they saw it in M0.2). The extra challenge with `string[]` previews the arrays of M0.6.
