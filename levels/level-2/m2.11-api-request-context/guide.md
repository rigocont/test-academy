# M2.11 APIRequestContext (16 h)

## Objective

Create your own API contexts with a `baseURL` and default headers so you do not repeat configuration.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | The `request` fixture vs `request.newContext()` |
| 25 min | `baseURL`, `extraHTTPHeaders` and `dispose()` |
| 25 min | Demo with the orders API |
| 20 min | Assertions on body, headers and status |

## Key concepts

```ts
import { request as playwrightRequest } from '@playwright/test';

const api = await playwrightRequest.newContext({
  baseURL: 'http://localhost:3000',
  extraHTTPHeaders: { Authorization: `Bearer ${token}` },
});
await api.get('/api/orders', { params: { status: 'paid', perPage: 5 } });
await api.post('/api/orders', { data: { customer, zip, products } });
await api.dispose();                // frees the context when you finish
```

`toMatchObject` checks only the fields you care about; `toEqual` requires everything to be equal:

```ts
expect(order).toMatchObject({ status: 'pending', total: 498 });
```

## Lab (4 h + 12 h of practice)

In `lab.spec.ts` create `api` in `beforeAll` and solve the 5 tests.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_11_request_specification/`.
Run it with `mvn test -Dtest='academy/level2/m2_11_request_specification/**'` from `selenium-java/`.

The Java equivalent of `APIRequestContext` is a `RequestSpecification`. You build it once with `RequestSpecBuilder` (base URI, JSON, `Authorization` header) and every test starts from it: `given().spec(api)`. Solve `RequestSpecificationLabTest.java`.

## Review questions

1. Why do you have to call `dispose()`?
2. When would you use `toMatchObject` instead of `toEqual`?
