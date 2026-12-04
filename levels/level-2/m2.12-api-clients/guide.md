# M2.12 Reusable API utilities (14 h)

## Objective

Build a typed API client: the equivalent of a Page Object, but for the API.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | The problem: paths, headers and JSON repeated in every test |
| 30 min | Designing one client per resource: `ApiClient` and `OrdersClient` |
| 20 min | Typing responses with `interface` |
| 20 min | "Raw" methods and "Ok" methods |

## Key concepts

```ts
export class OrdersClient extends ApiClient {
  create(order: NewOrder): Promise<APIResponse> {          // raw: does not check, useful for testing errors
    return this.post('/api/orders', order);
  }
  async createOk(order: NewOrder): Promise<Order> {        // Ok: checks and returns the typed body
    const response = await this.create(order);
    expect(response.status(), await response.text()).toBe(201);
    return response.json();
  }
}
```

| Use the raw method when | Use the Ok method when |
|---|---|
| The test checks the response (errors, status) | The call is data preparation |

The framework's `orders` fixture already hands over an `OrdersClient` with the token set.

## Lab (4 h + 10 h of practice)

Complete `framework/clients/OrdersClient.ts`. Run `npx playwright test m2.12`.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_12_api_clients/`, code in `selenium-java/src/test/java/academy/framework/clients/OrdersClient.java`.
Run it with `mvn test -Dtest='academy/level2/m2_12_api_clients/**'` from `selenium-java/`.

The tests in `ApiClientsLabTest.java` are already written. Complete `OrdersClient`. `ApiClient` (base class with the `RequestSpecification`), the Jackson records in `Types` and `Generators` are complete.

- Methods that return `Response` check nothing, so tests can check errors.
- The `...Ok` methods check the code and return the typed body: `.extract().as(Order.class)`. For a generic type, use `.as(new TypeRef<Paged<Order>>() {})`.

## Review questions

1. What does a test gain by using the client instead of `request` directly?
2. Why does `createOk` include the response body in the `expect` message?
