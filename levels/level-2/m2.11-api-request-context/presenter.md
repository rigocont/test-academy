# Presenter notes: M2.11 APIRequestContext

## Before the class

- Open `m2.11-api-request-context/lab.spec.ts` and review the `beforeAll` the learners must complete.
- Prepare a test that creates a context and does not free it, to show the warning.

## Session script

1. **`request` vs `newContext()` (20 min).** The `request` fixture lives as long as one test. `newContext()` creates a client you can configure and share within a file, but you close it yourself.
2. **Configuration (25 min).** `baseURL` and `extraHTTPHeaders` with the token: you no longer repeat the header in every call. `dispose()` in `afterAll`.
3. **Orders demo (25 min).** Create an order, fetch it by id, find it with a customer filter, change it to paid.
4. **Assertions (20 min).** `toMatchObject` vs `toEqual` with an order: `toEqual` fails because of the `id` and `notes`; `toMatchObject` checks only what matters. Also check a response header.

## Common mistakes

- Forgetting `dispose()` and leaving connections open.
- Creating the context in `beforeAll` along with its data: the tests end up sharing an order.
- Using `toEqual` with objects that carry generated ids or dates.

## Reference answers

1. To free the context's connections and memory; without it the run may hang or consume resources.
2. When the response has fields you do not control (id, dates) or that are not relevant to the case.

## Wrap-up

Remind them of the level's rule: the context can be shared; the data cannot.
