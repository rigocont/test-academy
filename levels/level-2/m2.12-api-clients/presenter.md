# Presenter notes: M2.12 Reusable API utilities

## Before the class

- Open `framework/clients/ApiClient.ts` (complete), `OrdersClient.ts` (stub) and `types.ts`.
- Have an M2.11 test with repeated paths and headers at hand for the "before".

## Session script

1. **The problem (20 min).** Show 4 tests with `'/api/orders'`, the header and `.json()` repeated. Change the API path and count how many places you have to touch.
2. **One client per resource (30 min).** `ApiClient` sets the token; `OrdersClient` knows the orders paths. Implement `create` and `getOne` live.
3. **Typing responses (20 min).** With `Promise<Order>` the editor autocompletes `order.status` and flags `order.state` as an error.
4. **Raw and Ok (20 min).** `create` returns the response to test errors; `createOk` checks 201 and returns the order to prepare data. Show the `createOk` failure message with the error body included.

## Common mistakes

- Methods that always check 2xx: you can no longer test errors.
- Returning `any` instead of the type.
- Putting test case assertions inside the client.

## Reference answers

1. It reads in business language, it does not repeat paths or headers, and if the API changes it is fixed in one place.
2. So that, if it fails, the report shows why the server rejected the order without having to debug.

## Wrap-up

The framework's `orders` fixture already hands over an `OrdersClient` with the token: they will use it from M2.13 on.
