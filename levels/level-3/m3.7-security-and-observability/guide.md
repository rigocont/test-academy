# M3.7 API security and observability (10 h)

## Objective

Add to the suite the security tests a QA can run on every PR, and use correlation ids
and logs to find problems that do not show in the status code.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 30 min | OWASP API Security Top 10 seen from the tests |
| 20 min | Authorization matrix: every route × every role × no token |
| 15 min | XSS: why user data is shown as text |
| 25 min | Observability: X-Request-Id, logs, distributed tracing. "A 200 that is wrong" |

## Key concepts

| Risk (OWASP API Top 10) | Test you can automate |
|---|---|
| API1 Broken object level authorization (BOLA) | User A asks for `/orders/:id` of user B → 403 or 404 |
| API2 Broken authentication | No token, invalid token, expired token → 401 |
| API3 Broken object property level authorization (mass assignment) | Send `status`, `total`, `role` in the POST → they are ignored |
| API4 Unrestricted resource consumption | `perPage=100000` → it is capped or answers 400 |
| API5 Broken function level authorization | A normal user calls an admin route → 403 |

- **Generate the tests from a table.** A `PROTECTED_ROUTES` list and a `for` produce the whole
  matrix. When someone adds a route, they add it to the list and get its tests.
- **XSS:** save a value with HTML (`<img src=x onerror=...>`) and check that the page shows it as text
  and that the script did NOT run. In this app, `orders.html` escapes the customer with `escapeHtml()`.
- **Correlation id:** the server returns `X-Request-Id` on every response. If your test sends it,
  you can search the backend logs for exactly that request. Run the server with
  `LOG_REQUESTS=1 npm run app` to see the ids.
- **Distributed tracing** (OpenTelemetry, Jaeger, Datadog): the same id travels through every service.
  When a test fails, paste the id into the tool and you see which service broke.
- **"A 200 that is wrong":** a successful response with another user's data, or a total calculated wrong.
  Schemas (M3.5) and business assertions catch it; the status code does not.
- **HATEOAS:** some APIs include in the response the links for what you can do next
  (`_links: { pay: ... }`). Test that only the actions allowed for that status show up.

## Lab (3 h + 5 h of practice)

Solve `lab.spec.ts`. Run `npx playwright test m3.7`.

**Challenge:** remove `escapeHtml()` from `app/public/orders.html`, run the XSS test and confirm that it fails.
Undo the change.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level3/m3_7_security_and_observability/`.
Run it with `mvn test -Dtest='academy/level3/m3_7_security_and_observability/**'` from `selenium-java/`.

Solve `SecurityLabTest.java`. The authorization matrix is two `@ParameterizedTest` with `@CsvSource`, using `given().request(Method.valueOf(method), route)`. For the XSS test, check with `executeScript("return window.xss")` that the injected code did not run.

## Review questions

1. Why can 404 be a better answer than 403 when someone asks for another person's order?
2. What is the difference between authentication and authorization?
3. A test fails with a 500 in CI. How do you use the X-Request-Id to find the cause?
4. Which security tests are NOT QA's job, and whose are they?
