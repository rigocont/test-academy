# Level 0. Foundations

**For whom:** manual QA who does not program or has never used Git or a terminal.
**Goal:** have the minimum programming and tools to start automating. It is not a development course.
**Guided hours:** 80 h (~14 weeks at 6 h/week).
**Language:** the one of the learner's [track](../02-tracks.md): TypeScript (Playwright track) or Java (Selenium track). The topics below use TypeScript as the example; in Java they map to `int`/`String`/`boolean`, methods, `List` and `record`, classes and `CompletableFuture`.
**Prerequisite:** manual QA fundamentals (STLC, types of testing, test cases, defect reporting). If they do not have them, they take module M0.0 first.

## Modules

| # | Module | Topics | Live | Lab | Hours |
|---|---|---|---|---|---|
| M0.0 | QA fundamentals (optional) | STLC, testing principles, types of testing, black box, defect life cycle, case vs scenario, good bug report | Review with real examples | Write 10 test cases for a practice app | Outside the 80 h |
| M0.1 | Work environment | Basic terminal, Node.js, npm, VS Code and extensions, running a `.ts` file | Guided installation | Get the environment ready and run "hello world" | 6 h |
| M0.2 | Git for everyday work | Local vs remote repo, `clone`, `status`, `add`, `commit`, `push`, `pull`, first pull request | Demo of the full flow | Fork, clone and deliver the first PR | 10 h |
| M0.3 | Variables and types | `let`, `const`, `string`, `number`, `boolean`, `null`/`undefined`, type inference, template strings | Why TypeScript warns about errors before running | Exercises with tests that check the answer | 8 h |
| M0.4 | Conditionals and loops | `if`/`else`, `switch`, comparison and logical operators, `for`, `for...of`, `while` | QA cases: validating ranges, going through lists | Boundary value and data list exercises | 10 h |
| M0.5 | Functions | Parameters, return, types in functions, arrow functions, scope, pure functions | "A test is a function" | Write reusable validation functions | 10 h |
| M0.6 | Arrays and objects | Arrays, `map`, `filter`, `find`, objects, interfaces and `type` | Test data as objects | Transform test data into JSON | 10 h |
| M0.7 | Basic classes | Class, properties, methods, constructor, `this` | The basis of the Level 2 Page Object | Model a "user" and a "cart" | 8 h |
| M0.8 | Asynchrony (introduction) | What a promise is, `async`/`await`, why the browser is asynchronous | The minimum to understand Playwright | Read and fix code with a missing `await` | 6 h |
| M0.9 | HTTP and APIs without code | HTTP methods, request and response, status codes, headers, query params, body, JSON | Explore a public API in the browser and in an HTTP client | Document 5 endpoints with their request and response | 12 h |

## Final project

**"Test data validator":** a small TypeScript program that reads a JSON file
of users, validates rules (email, age in range, required fields) and shows a
report in the console. It is delivered as a pull request with at least 3 commits.

## Exit criteria

The person can, without help:

- Write and run a TypeScript file with functions, loops and conditionals.
- Explain what `await` does and when it is needed.
- Clone a repo, create a commit and open a pull request.
- Read a JSON response from an API and say what status code they expected.
- Answer the Git and API A questions of the placement exam at a "Competent" level.
