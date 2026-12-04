# Presenter notes: M0.9 HTTP and APIs without code

## Before the class

- Start the store (`npm run app`) and have DevTools open on the Network tab.
- Try the `curl` commands from the guide. On Windows use `curl.exe` in PowerShell or the Git Bash terminal.
- Run `curl -X POST http://localhost:3000/api/reset` at the end of the demo to leave the data clean.

## Session script

1. **What an API is (20 min).** Reload the products page with Network open and point out the call to `/api/products`. The screen is just one way of showing what the API returns.
2. **Request and response (25 min).** In the Network tab, go through the method, URL, headers, query params, body and status of a real request.
3. **Demo with browser, DevTools and `curl` (30 min).** `GET /api/products/3` (200), `/api/products/99` (404), a valid `POST /api/users` (201) and one without an email (400). Ask them to predict the code before each one.
4. **Documenting an endpoint (15 min).** Fill in the first case of `endpoints.md` together: method and URL, headers, body, expected and actual status, response.

## Common mistakes

- Forgetting `Content-Type: application/json` in the POST and getting a 400.
- Single quotes inside the JSON on Windows: use escaped double quotes or Git Bash.
- Confusing 401 (we do not know who you are) with 403 (we know who you are and you are not allowed).

## Reference answers

1. GET, POST, PUT, PATCH and DELETE.
2. It reads a resource without modifying it.
3. A number that sums up the result: 200 OK, 201 Created, 204 No Content, 400 Bad Request, 404 Not Found, 500 Internal Server Error.

## Wrap-up

The 5 cases in `endpoints.md` are automated in M1.9. Ask them to include at least one 400 and one 404.
