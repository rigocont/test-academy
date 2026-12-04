# Presenter notes: M3.7 API security and observability

## Before the class

- Start the store with `LOG_REQUESTS=1 npm run app` to show the ids in the log.
- Prepare the challenge: a copy of `orders.html` without `escapeHtml()` to show XSS in action (do not push it).

## Session script

1. **OWASP API Top 10 from the tests (30 min).** Go through the table in the guide. For each risk, ask what concrete test they would write for their API.
2. **Authorization matrix (20 min).** Build `PROTECTED_ROUTES` and generate with a `for` the tests with no token and with an invalid token. When someone adds a route, they add it to the list and get its tests.
3. **XSS (15 min).** Create an order with a customer `<img src=x onerror=...>`. On the page without escaping, the script runs; with `escapeHtml()`, it shows as text. Check both things in the test.
4. **Observability (25 min).** Send `X-Request-Id` from the test and search for it in the server log. Explain distributed tracing: the same id travels through every service. Close with "a 200 that is wrong": another user's data or a total calculated wrong.

## Common mistakes

- Testing only "no token" and not "invalid token" or "another user's token".
- Checking that the XSS "does not show" instead of checking that the script did not run.
- Promising that these tests replace a security audit.

## Reference answers

1. Because 403 confirms the resource exists; 404 gives no information to someone probing other people's ids.
2. Authentication: who you are. Authorization: what you are allowed to do.
3. Search for the id in the service logs or in the tracing tool to see which service failed and with what error.
4. Pentesting, deep dynamic scanning, dependency and infrastructure review: they belong to the security team. QA helps integrate them into the pipeline.

## Wrap-up

Challenge: remove `escapeHtml()` locally, see the test fail and undo the change.
