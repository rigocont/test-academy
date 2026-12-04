# M1.9 First API tests (12 h)

## Objective

Automate API tests with Playwright, checking the status code and the content of the response.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 15 min | Why test through the API: faster and more stable than through the UI |
| 30 min | The `request` fixture: `get`, `post`, `delete`, `params`, `data` |
| 25 min | Checking status, body and errors |
| 20 min | Test data: leave the environment as you found it |

## Key concepts

```ts
test('GET a product', async ({ request }) => {
  const response = await request.get('/api/products/3');   // uses the baseURL
  expect(response.status()).toBe(200);
  const product = await response.json();
  expect(product.name).toBe('Wireless headphones');
});

// Query params
await request.get('/api/products', { params: { category: 'home' } });

// JSON body
await request.post('/api/users', { data: { name: 'Rosa', email: 'rosa@example.com' } });

// Check that it was 2xx
await expect(response).toBeOK();

// Check only some fields of an object
expect(user).toMatchObject({ name: 'Rosa', role: 'qa' });
expect(user.id).toEqual(expect.any(Number));
```

**What to check besides the status:** the fields and their types, the error messages, that what was created
can be fetched and that what was deleted no longer exists.

**Test data:** tests that create or delete change the server. In this lab each test
calls `/api/reset` at the start and the file runs serially so they do not step on each other.
In Level 2 you learn to isolate data so you can run in parallel.

## Lab (4 h + 6 h of practice)

1. Solve the 6 pending tests in `lab.spec.ts`.
2. Automate the 5 endpoints you documented in M0.9.

**Selenium + Java track:** Selenium only drives browsers, so API tests use **REST Assured**.
Solve the 6 pending tests in `academy/level1/m1_9_first_api_tests/ApiLabTest.java` and automate your 5 endpoints from M0.9.

## Selenium + Java track

```java
given()
    .contentType(ContentType.JSON)
    .body(Map.of("name", "Rosa Díaz", "email", "rosa@example.com"))
.when()
    .post("/api/users")
.then()
    .statusCode(201)
    .body("role", equalTo("qa"));
```

`given` is the Arrange, `when` the Act and `then` the Assert. `body("field", matcher)` reads the JSON
with a path, and the matchers (`equalTo`, `hasSize`, `everyItem`) come from Hamcrest.

## Review questions (REST API A and B questions from the exam)

1. What is a status code? Name a few.
2. How do you check a response beyond the status code?
3. Why does this suite run serially?

## For the instructor

- Show how the same check through the UI ("home" products) takes several times longer than through the API.
