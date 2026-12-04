# M0.9 HTTP and APIs without code (12 h)

## Objective

Understand how a REST API works and validate it by hand before automating it in Level 1.
Matches **REST API Basic** in the framework.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | What an API is and what happens when the browser asks for a page |
| 25 min | Request and response: method, URL, headers, query params, body, status code |
| 30 min | Demo: explore the store's API with the browser, DevTools and `curl` |
| 15 min | How to document an endpoint |

## Key concepts

| Method | What for | Example in the store |
|---|---|---|
| `GET` | Read | `GET /api/products` |
| `POST` | Create | `POST /api/users` |
| `PUT` / `PATCH` | Update | (not in the store) |
| `DELETE` | Delete | `DELETE /api/users/3` |

| Code | Means |
|---|---|
| 200 OK | All good |
| 201 Created | The resource was created |
| 204 No Content | Fine, but with no body (for example when deleting) |
| 400 Bad Request | The data you sent is wrong |
| 401 / 403 | Not authenticated / not allowed |
| 404 Not Found | Does not exist |
| 500 Internal Server Error | The server failed |

**Parts of a request:**

```text
POST /api/users?source=academy          ← method, path and query param
Content-Type: application/json          ← header

{ "name": "Ana", "email": "ana@example.com" }   ← body
```

## The practice store's API

With `npm run app` running:

| Endpoint | What it does |
|---|---|
| `GET /api/products` | Product list. Accepts `?category=home`. Takes 600 ms on purpose. |
| `GET /api/products/:id` | One product, or 404 if it does not exist |
| `GET /api/users` | User list |
| `GET /api/users/:id` | One user, or 404 |
| `POST /api/users` | Creates a user. Requires `name` and a valid `email`. Returns 201, or 400 with `{ "error": ... }` |
| `DELETE /api/users/:id` | Deletes a user. Returns 204, or 404 |
| `POST /api/reset` | Resets the users to the initial data |

Try it from the terminal:

```bash
curl -i http://localhost:3000/api/products/3
curl -i -X POST http://localhost:3000/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Rosa","email":"rosa@example.com"}'
```

## Lab (4 h + 6 h of practice)

Create `endpoints.md` in your branch and document 5 cases, each with: method and URL, headers,
body sent, expected and actual status code, and the response body.
Include at least one error case (400 and 404). In lab M1.9 you will automate them.

## Review questions (REST API A questions from the exam)

1. What are the most common HTTP methods?
2. What does a `GET` do?
3. What is a status code? Name a few.

## For the instructor

- In DevTools (Network tab) show the call to `/api/products` when the products page loads: it connects UI and API.
