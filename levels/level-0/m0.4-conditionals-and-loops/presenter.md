# Presenter notes: M0.4 Conditionals and loops

## Before the class

- Open the M0.4 exercise and have the `isValidAge` function ready for the boundary values case.
- Prepare the table of ages 17, 18, 99 and 100 on a sheet to draw it.

## Session script

1. **Comparisons and `if` (25 min).** Use HTTP codes as the example: 2xx is success, 404 is not found. Show `'1' == 1` in the Node console to justify always using `===`.
2. **`switch` (15 min).** Turn a long `if/else if` into a `switch` and ask which one reads better.
3. **Loops (30 min).** Classic `for` to count, `for...of` to go through test results, `while` to "repeat until". Warn about infinite loops and how to stop them with Ctrl+C.
4. **QA case: boundary values (20 min).** Write `age > 18` on purpose, run the tests and let them discover why 18 fails. That is the boundary value technique they will see in depth in Level 2.

## Common mistakes

- `>` instead of `>=` at the boundaries.
- Forgetting `break` in a `switch` and falling into the next case.
- Using `for...in` on an array (it goes through the indexes as text) instead of `for...of`.

## Reference answers

1. Because errors cluster at the edges: a `>` instead of `>=` is only caught by testing right at the boundary and just outside it.
2. When you compare a single variable against many fixed values.
3. `for` controls an index; `for...of` hands you each element directly.

## Wrap-up

Ask them to explain in one line in their PR which boundary case failed first for them.
