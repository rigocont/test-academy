# Presenter notes: M1.9 First API tests

## Before the class

- Have a learner's `endpoints.md` from M0.9 to automate one of their cases live.
- Prepare two tests that check "home products": one through the UI and one through the API, to compare times.

## Session script

1. **Why through the API (15 min).** Run both versions of "home products" and compare the time in the report. The API does not depend on the screen, so it is faster and more stable.
2. **The `request` fixture (30 min).** `get` with `params`, `post` with `data`, `delete`. Show that it uses the `baseURL` just like `page`.
3. **Checking status, body and errors (25 min).** `status()`, `toBeOK()`, `json()`, `toMatchObject` and `expect.any(Number)`. Create a user without an email and check the 400 and the error message.
4. **Test data (20 min).** Tests that create and delete modify the server. That is why this file calls `/api/reset` and runs serially. Mention that in Level 2 they will learn to isolate data to run in parallel.

## Common mistakes

- Checking only the status and not the body.
- Forgetting `await` on `response.json()`.
- Removing serial mode and seeing random failures because the tests reset each other's data.

## Reference answers

1. The number that sums up the result: 200, 201, 204, 400, 401, 403, 404, 500.
2. By checking the fields and types of the body, the error messages, that what was created can be fetched and that what was deleted no longer exists.
3. Because they all share the same users and call `/api/reset`; in parallel one test would wipe another's data.

## Wrap-up

Second part of the lab: automate the 5 endpoints they documented in M0.9.
