# M2.1 Applied OOP for tests (12 h)

## Objective

Use abstract classes, inheritance, overriding and composition to make test code reusable.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 15 min | Why tests need design too: the cost of maintaining duplicated code |
| 25 min | Inheritance and abstract classes: the framework's `BasePage` |
| 20 min | Overriding (`override`, `super`) |
| 30 min | Composition vs inheritance: "is a" vs "has a" |

## Key concepts

```ts
abstract class BasePage {                // cannot be created with new: it is a template
  abstract readonly path: string;        // each child MUST define it
  constructor(protected readonly page: Page) {}
  async open() { await this.page.goto(this.path); }   // inherited by all of them
}

class LoginPage extends BasePage {       // LoginPage IS A BasePage
  readonly path = '/';
}

class ReportWithSlow extends TextReport {
  override format(r: Result[]) {
    return super.format(r) + ' | slow: ...';  // reuses the parent's code and adds to it
  }
}

class Run {                              // Run HAS A Report (composition)
  constructor(private readonly report: Report) {}
}
```

| Modifier | Who can see it |
|---|---|
| `public` (default) | Everyone |
| `protected` | The class and its children |
| `private` | Only the class |
| `readonly` | Assigned once and never changes |

**Rule of thumb:** use inheritance for stable "is a" relationships (every page is a page).
Use composition for everything else (a page *has* a header). In the framework,
`BasePage` has a `Header`: pages do not inherit from it.

## Lab (4 h + practice)

Complete `exercise.ts` and run `npx playwright test m2.1`. Then read
`framework/pages/BasePage.ts` and `framework/components/Header.ts` and identify
where there is inheritance and where there is composition.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_1_applied_oop/`, code in `selenium-java/src/main/java/academy/level2/m2_1_applied_oop/`.
Run it with `mvn test -Dtest='academy/level2/m2_1_applied_oop/**'` from `selenium-java/`.

Complete `TextReport`, `JsonReport`, `TextReportWithSlow` and `Run`. `Report` is already the abstract base class.

- Java says the same things with keywords: `abstract class`, `extends`, `@Override` and `super.format(...)`.
- `Result` is a `record`, so nobody can change it. That is why `Run.results()` only has to copy the list (`List.copyOf`).
- There is no JSON library in this exercise. Build the string yourself (`String.formatted`, `String.join`).

## Review questions

1. Why is `Report` abstract?
2. What happens if you do not call `super.format()` in the override?
3. Why does `results()` return a copy?
4. (Exam question C) Explain method overriding.
