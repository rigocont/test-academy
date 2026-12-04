# M2.8 Reading and refactoring someone else's code (8 h)

## Objective

Recognize problems in inherited test code and improve it without changing what it checks.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 25 min | Code smells in tests |
| 25 min | Refactoring safely: first make it pass, then improve, then run again |
| 30 min | Live PR review |
| 10 min | How to give useful review comments |

## Key concepts

| Code smell | Symptom | Fix |
|---|---|---|
| Empty names | `test1`, `login test 2` | The name states the expected result |
| Giant test | Checks 5 things; if the first fails you know nothing about the others | One test per behavior |
| Copied setup | The same login in every test | Fixture |
| Structural locators | `ul li:nth-child(4) button` | Page Object with locators by role |
| Fixed waits | `waitForTimeout(1000)` | Web-first assertions |
| Assertions that do not wait | `expect(await x.textContent())` | `await expect(x).toHaveText()` |
| Magic data | Numbers and text with no explanation | Explicit names or constants |
| Hand-built URL | `'http://localhost:' + ...` | `baseURL` |

**Refactoring safely:**

1. Run the tests and confirm they pass.
2. Change one thing.
3. Run again. If something fails, the last change is the culprit.
4. Repeat.

**Useful review comments:** say what, why and a suggestion. "This `nth-child(4)` breaks if
the product order changes; can we use `productsPage.card('Thermal mug')`?"

## Lab (4 h + 2 h of practice)

1. Before touching any code, list every code smell in `lab.spec.ts` in your PR.
2. Refactor using the framework. The tests must keep passing.
3. Review a classmate's PR with the table above.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_8_refactoring/`.
Run it with `mvn test -Dtest='academy/level2/m2_8_refactoring/**'` from `selenium-java/`.

`RefactoringLabTest.java` passes, but it is full of smells: `Thread.sleep`, `nth-child` selectors, `assertEquals` on `getText()` (it checks only once), a browser built by hand in every test, and names like `test1`, `d`, `o`. Refactor it with `StoreExtension` and the Page Objects, without changing what it checks.

## Review questions

1. Why do you not refactor a test that is failing?
2. How do you avoid redundant coverage when splitting a giant test?
