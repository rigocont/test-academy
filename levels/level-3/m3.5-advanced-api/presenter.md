# Presenter notes: M3.5 Advanced API

## Before the class

- Run `npm install` to have zod and open `schemas.ts` (stub) and `schemas.solution.ts`.
- Prepare an order response with a renamed field to show the zod error.

## Session script

1. **The contract is the whole shape (20 min).** Show a test with 5 separate `expect` calls and a response where `total` is called `amount`: the test only detects the field it checks.
2. **zod (40 min).** Build `OrderSchema` live: `object`, `number().int()`, `enum`, `array().nonempty()` and `.strict()`. Pass the modified response through `parse` and read the message: it says exactly which field failed.
3. **Types from the schema (20 min).** `type Order = z.infer<typeof OrderSchema>`. A single source of truth for the type and the validation.
4. **Asynchronous APIs (25 min).** `POST /api/reports` answers 202. Show a `waitForTimeout(2000)` and then `expect.poll` with `timeout` and `intervals`. Explain when to use `toPass()`.
5. **Contract testing (15 min).** Introduction: the consumer publishes what it expects and the provider verifies it in its CI. Covered in depth in T4.6.

## Common mistakes

- Using `.strict()` on contracts the team does not control and breaking the suite with every new compatible field.
- Checking only the happy path and not the error responses.
- Using `expect.poll` without a `timeout`, or with one shorter than the real time of the process.

## Reference answers

1. Fields that are missing, extra or changed type even if the test does not check them one by one.
2. That way every test checks the contract without writing anything extra, and the schema is kept in a single place.
3. When the backend adds compatible fields often and you do not control its pace of change: the suite breaks without a real error.
4. It fails when it reaches the `timeout`, showing the last value it got.

## Wrap-up

In their framework: one schema per endpoint and validation inside the API client.
