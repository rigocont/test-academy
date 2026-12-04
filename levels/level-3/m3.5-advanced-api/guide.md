# M3.5 Advanced API (16 h)

## Objective

Check complete contracts with schemas instead of field by field, and test asynchronous APIs
without fixed waits.

## Live session (2 h, designing validators)

| Time | Topic |
|---|---|
| 20 min | Why `expect(body.total).toBe(498)` is not enough: the contract is the whole shape |
| 40 min | zod: `object`, `enum`, `array`, `strict`, `discriminatedUnion`, `safeParse` |
| 20 min | Schemas as the source of types: `z.infer<typeof OrderSchema>` |
| 25 min | Asynchronous APIs: 202 Accepted and `expect.poll` |
| 15 min | Contract testing between teams (introduction, covered in depth in T4.6) |

## Key concepts

```ts
const OrderSchema = z.object({
  id: z.number().int().positive(),
  status: z.enum(['pending', 'paid', 'shipped', 'delivered', 'cancelled']),
  // ...
}).strict();                       // a new field is also a contract change

type Order = z.infer<typeof OrderSchema>;   // the type comes from the schema: a single source of truth

OrderSchema.parse(body);       // throws an error that says which field does not match
OrderSchema.safeParse(body);   // { success: false, error } without throwing
```

```ts
// Asynchronous API: POST answers 202 and the work finishes later.
await expect
  .poll(async () => (await (await request.get(`/api/reports/${id}`)).json()).status, {
    timeout: 5000,
    intervals: [250, 500, 1000],   // optional: how often it asks again
  })
  .toBe('ready');
```

- `.strict()` is a decision: it detects new fields, but breaks the test when the backend adds a
  compatible one. Use it on contracts your team controls.
- Also check the **error responses**: the frontend depends on `{ error }` as much as on the happy path.
- `expect.poll` retries the function, not the whole assertion. For several `expect` together use `expect(async () => {...}).toPass()`.
- The alternative to zod is **AJV** with JSON Schema, useful when the backend already publishes an OpenAPI spec.

## Lab (4 h + 10 h of practice)

1. Complete `schemas.ts`.
2. Solve `lab.spec.ts`. Run `npx playwright test m3.5`.
3. **In your framework:** add one schema per endpoint in `clients/schemas.ts` and validate inside the client,
   not in each test. That way every API test checks the contract without writing anything extra.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level3/m3_5_advanced_api/`, code in `selenium-java/src/test/resources/schemas/`.
Run it with `mvn test -Dtest='academy/level3/m3_5_advanced_api/**'` from `selenium-java/`.

Contracts are JSON Schema files in `src/test/resources/schemas/`. `error.json` is the example; you write `order.json`, `orders-page.json` and `report.json`. REST Assured checks them with `.body(matchesJsonSchemaInClasspath("schemas/order.json"))`. Use `"additionalProperties": false` so a new field is detected too.

For the asynchronous report, use Awaitility instead of `Thread.sleep`: `await().atMost(Duration.ofSeconds(5)).until(() -> status(id), equalTo("ready"))`. Solve `AdvancedApiLabTest.java`.

## Review questions

1. What does a schema detect that 5 separate `expect` calls do not?
2. Why validate inside the API client and not in each test?
3. When does `.strict()` do more harm than good?
4. What happens with `expect.poll` if the report never finishes?
