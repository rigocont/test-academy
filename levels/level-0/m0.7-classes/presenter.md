# Presenter notes: M0.7 Basic classes

## Before the class

- Open the M0.7 exercise (`Cart` and `User`) and its test file, with `beforeEach` visible.
- Have the store's login page open for the Page Object preview.

## Session script

1. **Class vs object (20 min).** The class is the cookie cutter, the object is the cookie. Create two `Counter`s with `new` and show that each one keeps its own count.
2. **Properties, methods, constructor and `this` (30 min).** Write `Counter` live. Delete a `this.` on purpose and read the TypeScript error with the group.
3. **`private` and `public` (15 min).** Try to modify `value` from outside and show the error. Explain that `private` protects the state so it only changes through the methods.
4. **Page Object preview (25 min).** Show `LoginPage` from the guide next to the real page. Have them identify which part of the class matches each field on the screen.

## Common mistakes

- Forgetting `this.` inside the methods.
- Forgetting `new` when creating the instance.
- Making everything `public` "so it works".

## Reference answers

1. The class defines the structure and behavior; the object is a concrete instance with its own data.
2. So nobody modifies the list from outside without going through `add` or `remove`, which validate the data.
3. If the page changes, it is fixed in one place and the tests read like user actions.

## Wrap-up

Point out the `beforeEach` in the test file: it creates a new object for each test. They will use it a lot in Level 1.
