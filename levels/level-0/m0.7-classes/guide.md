# M0.7 Basic classes (8 h)

## Objective

Create classes with properties, methods and a constructor. It is the basis of the Level 2 Page Object Model.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | What a class is and what an object (instance) is |
| 30 min | Properties, methods, constructor, `this` |
| 15 min | `private` and `public` |
| 25 min | Preview: what a Page Object looks like |

## Key concepts

```ts
class Counter {
  private value = 0;            // property: data the object keeps

  increment(): void {           // method: action the object performs
    this.value++;               // this = "this object"
  }

  current(): number {
    return this.value;
  }
}

const c = new Counter();        // new creates an instance
c.increment();
c.current();                    // 1

// Constructor with properties in one line
class User {
  constructor(public name: string, private password: string) {}
}
```

Level 2 preview. A Page Object is a class that represents a page:

```ts
class LoginPage {
  constructor(private page: Page) {}

  async logIn(username: string, password: string) {
    await this.page.getByLabel('Username').fill(username);
    await this.page.getByLabel('Password').fill(password);
    await this.page.getByRole('button', { name: 'Log in' }).click();
  }
}
```

## Lab (4 h)

Complete `Cart` and `User` in `exercise.ts`. Run `npx playwright test m0.7`.
Notice the `beforeEach` in the test file: you will use it a lot in Level 1.

**Selenium + Java track:** complete `Cart.java` and `User.java` in `academy/level0/m0_7_classes/`.
Run `mvn test -Dtest='academy/level0/m0_7_classes/**'`. The test uses `@BeforeEach`, the JUnit version of `beforeEach`.

## Selenium + Java track

Classes are where Java is most at home: every file is a class.

```java
public class User {
    private final String name;      // private + getter instead of a public field
    private boolean locked;

    public User(String name) { this.name = name; }
    public String getName() { return name; }
    public void lock() { locked = true; }
}
```

In Level 2 you use the same idea for Page Objects, in both tracks.

## Review questions

1. What is the difference between a class and an object?
2. Why is `items` `private`?
3. What is the advantage of putting a page's actions in a class?

## For the instructor

- The most common mistake is forgetting `this.`. TypeScript flags it; use it to teach how to read the error message.
