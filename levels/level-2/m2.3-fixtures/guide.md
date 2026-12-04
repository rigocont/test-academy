# M2.3 Fixtures (10 h)

## Objective

Prepare what each test needs with Playwright fixtures instead of repeated `beforeEach` and `new`.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | What a fixture is: `page` and `request` already are fixtures |
| 30 min | `test.extend`: creating your own fixtures |
| 20 min | Fixtures that depend on others, and options (`test.use`) |
| 20 min | Fixtures vs `beforeEach`: when to use each one |

## Key concepts

```ts
export const test = base.extend<{ loginPage: LoginPage }>({
  loginPage: async ({ page }, use) => {
    const loginPage = new LoginPage(page);   // 1. prepare
    await loginPage.open();
    await use(loginPage);                    // 2. hand it to the test
    // 3. whatever goes here runs when the test ends (cleanup)
  },
});

test('login', async ({ loginPage }) => { ... });   // requested by name
```

- A fixture **is only created if the test asks for it**. `beforeEach` always runs.
- Fixtures compose: `productsPage` uses `loginPage`, which uses `page`.
- **Options** are declared with `[defaultValue, { option: true }]` and changed with `test.use({ user: 'admin' })`.
- Tests import `test` and `expect` from `framework/fixtures`, not from `@playwright/test`.

## Lab (4 h + 6 h of practice)

Complete `productsPage`, `cartPage` and `checkoutPage` in `framework/fixtures.ts`.
Run `npx playwright test m2.3`.

**Challenge:** count the lines in `m2.2-page-object-model/lab.spec.ts` and in `m2.3-fixtures/lab.spec.ts`
for the same tests.

## Review questions

1. What is the difference between a fixture and a `beforeEach`?
2. What happens to the code that comes after `use()`?
3. How would you run the same test file with another user?
