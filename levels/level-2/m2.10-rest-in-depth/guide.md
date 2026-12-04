# M2.10 REST in depth (12 h)

## Objective

Test authentication, safe and idempotent methods and headers, not just the status code.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 25 min | Token authentication: login, `Authorization` header, 401 vs 403 |
| 25 min | Safe and idempotent methods |
| 20 min | Headers that matter: `Content-Type`, `Authorization`, `Accept` |
| 20 min | Pagination and filters |

## Key concepts

| Method | Safe (changes nothing) | Idempotent (repeating it leaves the same result) |
|---|---|---|
| GET | Yes | Yes |
| PUT | No | Yes |
| DELETE | No | Yes (the effect; the second response may be 404) |
| PATCH | No | It depends |
| POST | No | No: each call creates a resource |

| Code | What it means in the store |
|---|---|
| 401 Unauthorized | You did not send a token or it is not valid: "who are you?" |
| 403 Forbidden | We know who you are, but you cannot: locked user |
| 409 Conflict | The request clashes with the current state: transition not allowed |

```ts
const { token } = await (await request.post('/api/login', { data: { username, password } })).json();
await request.get('/api/orders', { headers: { Authorization: `Bearer ${token}` } });
```

The full orders API is documented at the top of `app/orders.mjs`.

## Lab (4 h + 8 h of practice)

Solve the 6 pending tests in `lab.spec.ts`. To practice with another API with
authentication, use `restful-booker.herokuapp.com`.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_10_rest_in_depth/`.
Run it with `mvn test -Dtest='academy/level2/m2_10_rest_in_depth/**'` from `selenium-java/`.

Solve `RestInDepthLabTest.java` with REST Assured.

- `given().auth().oauth2(token)` sends `Authorization: Bearer <token>`.
- `.extract().asString()` gets the body, so you can compare two responses.
- `.contentType(containsString("application/json"))` checks a header.

## Review questions (REST API B questions from the exam)

1. What does it mean for an HTTP method to be idempotent?
2. What are headers and why do they matter?
3. What is the difference between 401 and 403?
