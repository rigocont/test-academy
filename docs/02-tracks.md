![Testing Practice · Test Automation Academy](../assets/brand/banner.jpg)

# Tool tracks

The academy is **tool agnostic**: the curriculum, the levels, the exit criteria and the hours are
the same for everyone. What changes is the tool each learner practices with. There are two
**exercise tracks** in the same repo:

| Track | Folder | Language and tools | Status |
|---|---|---|---|
| Playwright + TypeScript | [`playwright-ts/`](../playwright-ts/README.md) | TypeScript, Playwright Test (UI and API) | Levels 0–3 complete |
| Selenium + Java | [`selenium-java/`](../selenium-java/README.md) | Java 21, Selenium WebDriver 4, JUnit 5, REST Assured, Maven | Levels 0–3 complete |

The theory lives once, in `levels/` (class guides, presenter notes, Level 4 workshops).
Each class guide teaches the concept first and then shows how it looks in each track.
Both tracks practice against the same store (`app/`), so a learner can compare their solution
with someone from the other track.

## Which track to choose

| If the learner... | Track |
|---|---|
| Will work on a project that already uses Selenium + Java | Selenium + Java |
| Will work on a web project without automation yet, or with JavaScript/TypeScript | Playwright + TypeScript |
| Does not know yet (bench, no account) | Playwright + TypeScript: faster feedback, less setup and auto-waiting make the first levels easier |

The placement exam is the same for both tracks. A learner can switch tracks between levels:
the concepts carry over, only the syntax changes.

## Module equivalence (Levels 0–1)

| Module | Playwright + TypeScript | Selenium + Java |
|---|---|---|
| M0.1 Environment | Node.js, npm, VS Code | JDK 21, Maven, IntelliJ (Node.js too, for the store) |
| M0.3–M0.7 Language | TypeScript: types, functions, arrays, objects, classes | Java: types, methods, `List`/`record`/streams, classes |
| M0.8 Asynchrony | Promises and `async`/`await` | `CompletableFuture`; why Selenium is synchronous but still needs waits |
| M1.1 First project | Playwright Test, `playwright.config.ts` | JUnit 5 + `ChromeDriver`, `pom.xml` |
| M1.3 Locators | `getByRole`, `getByLabel`, `getByTestId` | `By.id`, `By.name`, CSS with `data-testid`, XPath |
| M1.4 Assertions | Web-first `expect`, `expect.soft` | Wait, then JUnit `assertEquals`; `assertAll` |
| M1.5 Waits | Auto-waiting | Explicit `WebDriverWait` and `ExpectedConditions` |
| M1.6 Running and results | CLI, UI mode, HTML report | `mvn test`, `-Dtest`, Surefire reports |
| M1.7 Recording and debugging | Codegen, Inspector, trace | Selenium IDE, IntelliJ debugger |
| M1.8 Organizing | `test.describe`, `beforeEach` | `@Nested`, `@BeforeEach`, `@DisplayName` |
| M1.9 API | `request` fixture | REST Assured |

## Levels 2–4

- **Level 2** (Page Objects, fixtures, API clients, data-driven) and **Level 3** (architecture,
  CI/CD, mocking, schemas) are design skills: the guides explain them without depending on a tool,
  and each guide ends with a "Selenium + Java track" section. Both tracks have the labs:

| Module | Playwright + TypeScript | Selenium + Java |
|---|---|---|
| M2.2 Page Object Model | Page Objects that return `Locator` | Page Objects that return `By`, so the test can wait on them |
| M2.3 Fixtures | `test.extend()` | A JUnit 5 extension (`StoreExtension`) that injects pages as parameters; `@UseUser` |
| M2.5 Tricky cases | `page.on('dialog')`, `waitForEvent('popup')`, `contentFrame()` | `switchTo().alert()`, window handles, `switchTo().frame()`, a download folder |
| M2.11–M2.12 API | `APIRequestContext`, API client classes | `RequestSpecification`, API client classes with Jackson records |
| M2.13 Data-driven | A loop that creates one `test()` per case | `@ParameterizedTest` with `@CsvSource`, `@MethodSource`, `@CsvFileSource` |
| M2.14 UI + API | `addInitScript` to set `localStorage` | `JavascriptExecutor` to set `localStorage` |
| M2.15 Test design | Generated tests | `@TestFactory` dynamic tests and `@EnumSource` |
| M3.2 Session reuse | `storageState` | Log in once in `@BeforeAll` and copy `localStorage` |
| M3.3 Stability | `--repeat-each`, `--workers`, `test.step` | `@RepeatedTest`, JUnit 5 parallel mode, a `step()` helper |
| M3.4 CI/CD | Shards and blob reports | Matrix of test patterns, Surefire reruns and JUnit XML |
| M3.5 Contracts | zod schemas, `expect.poll` | JSON Schema files, Awaitility |
| M3.6 Mocking | `page.route()` | A WireMock server between the browser and the store |
| M3.12 Visual testing | `toHaveScreenshot()` | No lab: Selenium does not compare screenshots; it needs an extra tool |

- **Level 4** (leadership, strategy, mentoring) has no code and is the same for both tracks.

## Verifying the material

| Command | What it checks |
|---|---|
| `npm run verify-solutions` | Every Playwright solution passes its tests |
| `npm run verify-java` | Every Java solution passes its tests (needs JDK 21, Maven and Chrome) |

Both run in GitHub Actions on every pull request.
