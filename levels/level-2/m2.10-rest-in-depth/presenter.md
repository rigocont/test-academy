# Presenter notes: M2.10 REST in depth

## Before the class

- Read the header of `app/orders.mjs`: the whole orders API is documented there.
- Prepare requests in `curl` or in a tool like Bruno or Postman: login, GET with and without a token, PATCH with an invalid transition.

## Session script

1. **Token authentication (25 min).** Log in through the API and show the token. GET `/api/orders` without a token (401), with a token (200), and log in with the `locked` user (403). Ask them to explain the difference between 401 and 403 in their own words.
2. **Safe and idempotent (25 min).** Fill in the table with them. Demonstrate: `PUT /notes` twice leaves the same result; `POST` twice creates two orders; `DELETE` twice gives 204 and then 404.
3. **Headers (20 min).** `Content-Type`, `Authorization`, `Accept`. Send a body without `Content-Type` and look at the response.
4. **Pagination and filters (20 min).** `?status=paid&page=2&perPage=5`. Check that `total` does not change between pages and that `data` has at most `perPage` elements.

## Common mistakes

- Confusing 401 and 403.
- Writing `Bearer` without a space or in another format.
- Using the seed orders and changing their status (it affects other tests running in parallel).

## Reference answers

1. That repeating the same request leaves the server in the same state as making it once.
2. They are metadata of the request and response: content type, authentication, accepted format, cache. Without them the server may reject or misinterpret the request.
3. 401: we do not know who you are (the token is missing or invalid). 403: we know who you are and you are not allowed.

## Wrap-up

There are 6 tests. To practice with another authenticated API: `restful-booker.herokuapp.com`.
