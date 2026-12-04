# M1.2 Anatomy of a test (10 h)

## Objective

Turn a manual test case into a clear Playwright test, with the Arrange-Act-Assert structure.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 15 min | The parts of a test: `test`, `page`, `expect` |
| 25 min | Actions: `goto`, `click`, `fill`, `check`, `selectOption`, `press` |
| 30 min | Demo: from the manual test case "successful login" to the automated test |
| 20 min | Arrange-Act-Assert and why each test checks a single thing |

## Key concepts

```ts
import { test, expect } from '@playwright/test';

//    name that says what is expected       page fixture: a new, clean tab
test('locked user sees a message', async ({ page }) => {
  // Arrange: set up
  await page.goto('/');

  // Act: the action under test
  await page.getByLabel('Username').fill('locked');
  await page.getByLabel('Password').fill('secret123');
  await page.getByRole('button', { name: 'Log in' }).click();

  // Assert: check the result
  await expect(page.getByRole('alert')).toHaveText('This user is locked');
});
```

| Manual test case | Automated test |
|---|---|
| Precondition | Arrange |
| Steps | Act |
| Expected result | Assert |

**Each test is independent.** Playwright opens a new browser context for each
test: they do not share cookies or `localStorage`. That is why each test does its own login.

## Lab (4 h + practice)

Solve the 4 pending tests in `lab.spec.ts`. Then automate 3 of the test cases
you wrote in Level 0 (M0.0), in a new file on your branch.

**Selenium + Java track:** solve the 4 pending tests in `academy/level1/m1_2_anatomy_of_a_test/AnatomyLabTest.java`.

## Selenium + Java track

The same Arrange, Act, Assert structure, with JUnit:

```java
@Test
void successfulLoginGoesToProducts() {
    open("/");                                                        // Arrange
    driver.findElement(By.name("username")).sendKeys("standard");     // Act
    driver.findElement(By.name("password")).sendKeys("secret123");
    driver.findElement(By.cssSelector("button[type=submit]")).click();
    wait.until(ExpectedConditions.urlContains("products"));           // Assert
}
```

`findElement` fails at once if the element is not there yet: that is why the check waits first.

## Review questions

1. Why must each test be able to run on its own?
2. Which part of the manual case matches `expect`?
3. What happens if a test checks 5 different things and the first one fails?

## For the instructor

- Ask for test names that state the expected result. "Login test 2" is not accepted in the PR.
