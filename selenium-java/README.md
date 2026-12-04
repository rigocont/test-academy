![Testing Practice · Test Automation Academy](../assets/brand/banner.jpg)

# Selenium + Java track

Exercises and labs of the academy with **Java 21, Selenium WebDriver 4, JUnit 5 and REST Assured**,
built with Maven. The theory is shared with the other track and lives in [`levels/`](../levels);
see [Tool tracks](../docs/02-tracks.md).

## Getting started

You need JDK 21, Maven 3.9, Chrome and Node.js 20 (Node.js runs the practice store).

```bash
cd selenium-java
mvn test -Plevel0        # Level 0 exercises (at first almost all of them fail: that is normal)
mvn test -Plevel1        # Level 1 labs
mvn test -Plevel2        # Level 2: framework and labs
mvn test -Plevel3        # Level 3 labs
mvn test -Dtest='academy/level1/m1_3_locators/**'    # one module
HEADED=true mvn test -Dtest='academy/level1/m1_3_locators/**'   # watching the browser
```

The UI tests start the practice store (`node app/server.mjs`) on their own if it is not running.
Selenium Manager downloads the right ChromeDriver the first time. If you use another Chrome or
Chromium binary, point to it with `CHROME_BIN=/path/to/chrome`.

## Structure

| Folder | What is in it |
|---|---|
| `src/main/java/academy/level0/` | Level 0 exercises: you complete the `TODO`s in each `Exercise.java` (and `Cart`/`User` in M0.7) |
| `src/test/java/academy/level0/` | The tests that check the Level 0 exercises (do not change them) |
| `src/test/java/academy/level1/` | Level 1 labs: each pending test calls `unsolved("...")` with the instruction |
| `src/test/java/academy/support/` | `UiTest` (opens Chrome and the store), `Store` (login and product helpers), `StoreServer` |
| `src/test/java/academy/framework/` | The Level 2 framework you complete and reuse (see below) |
| `src/main/java/academy/level2/`, `level3/` | Level 2–3 exercises in plain Java (OOP, collections, patterns, metrics) |
| `src/test/java/academy/level2/`, `level3/` | Level 2–3 labs and the tests of those exercises |
| `src/test/resources/` | `data/products.csv` and the JSON Schemas of M3.5 (`schemas/`) |
| `ci/ci-template.yml` | M3.4 pipeline template for GitHub Actions |
| `solutions/src/` | Reference solutions, with the same paths as `src/`. For instructors |

| Module | Exercise or lab |
|---|---|
| M0.3 Variables | `level0/m0_3_variables/Exercise.java` |
| M0.4 Conditionals and loops | `level0/m0_4_conditionals_and_loops/Exercise.java` |
| M0.5 Functions | `level0/m0_5_functions/Exercise.java` |
| M0.6 Arrays and objects | `level0/m0_6_arrays_and_objects/Exercise.java` |
| M0.7 Classes | `level0/m0_7_classes/Cart.java` and `User.java` |
| M0.8 Asynchrony | `level0/m0_8_async/Exercise.java` |
| M1.1 First project | `level1/m1_1_first_project/FirstProjectLabTest.java` |
| M1.2 Anatomy of a test | `level1/m1_2_anatomy_of_a_test/AnatomyLabTest.java` |
| M1.3 Locators | `level1/m1_3_locators/LocatorsLabTest.java` |
| M1.4 Assertions | `level1/m1_4_assertions/AssertionsLabTest.java` |
| M1.5 Waits | `level1/m1_5_waits/WaitsLabTest.java` |
| M1.8 Organizing tests | `level1/m1_8_organizing_tests/OrganizingLabTest.java` |
| M1.9 First API tests | `level1/m1_9_first_api_tests/ApiLabTest.java` |

| M2.1 Applied OOP | `level2/m2_1_applied_oop/` (TextReport, JsonReport, TextReportWithSlow, Run) |
| M2.2 Page Object Model | `framework/pages/` (tests in `level2/m2_2_page_object_model/`) |
| M2.3 Fixtures | `framework/Fixtures.java` (tests in `level2/m2_3_fixtures/`) |
| M2.4 Advanced locators | `framework/pages/OrdersPage.java` (tests in `level2/m2_4_advanced_locators/`) |
| M2.5 Tricky cases | `level2/m2_5_tricky_cases/TrickyCasesLabTest.java` |
| M2.6 Debugging | `level2/m2_6_debugging/DebuggingLabTest.java` (5 tests that fail on purpose) |
| M2.7 Collections and data | `level2/m2_7_collections_and_data/Exercise.java` |
| M2.8 Refactoring | `level2/m2_8_refactoring/RefactoringLabTest.java` (passes; you refactor it) |
| M2.10 REST in depth | `level2/m2_10_rest_in_depth/RestInDepthLabTest.java` |
| M2.11 Request specification | `level2/m2_11_request_specification/RequestSpecificationLabTest.java` |
| M2.12 API clients | `framework/clients/OrdersClient.java` (tests in `level2/m2_12_api_clients/`) |
| M2.13 Data-driven | `level2/m2_13_data_driven/DataDrivenLabTest.java` |
| M2.14 UI + API | `framework/Fixtures.java`, `ordersPage` (tests in `level2/m2_14_ui_and_api/`) |
| M2.15 Test design | `level2/m2_15_test_design/TestDesignLabTest.java` |
| M3.1 Architecture | `level3/m3_1_architecture/` (OrderBuilder, Retry, Repository, UsersRepository) |
| M3.2 Configuration and environments | `level3/m3_2_configuration_and_environments/Exercise.java` and `SessionReuseLabTest.java` |
| M3.3 Scale and stability | `level3/m3_3_scale_and_stability/Exercise.java` and `StabilityLabTest.java` |
| M3.4 CI/CD | `ci/ci-template.yml` |
| M3.5 Advanced API | `src/test/resources/schemas/` and `level3/m3_5_advanced_api/AdvancedApiLabTest.java` |
| M3.6 Mocking | `level3/m3_6_mocking/MockingLabTest.java` (WireMock) |
| M3.7 Security and observability | `level3/m3_7_security_and_observability/SecurityLabTest.java` |
| M3.9 Metrics | `level3/m3_9_metrics/MetricsReporter.java` |
| M3.10 Root cause | `level3/m3_10_root_cause/Exercise.java` |

M0.1, M0.2, M0.9, M1.6, M1.7, M1.10, M2.9, M2.16, M3.8, M3.11 and M3.12 are activities or have no Java
lab: the class guide says what to do in this track. Level 4 has no code.

## The Level 2 framework

```text
src/test/java/academy/framework/
├── StoreExtension.java     ✅ JUnit 5 extension: injects pages, clients and the browser as parameters
├── UseUser.java            ✅ @UseUser("admin") changes the user of a test or a class
├── Fixtures.java           ✏️ M2.3 (productsPage, cartPage, checkoutPage) and M2.14 (ordersPage)
├── support/Browser.java    ✅ creates Chrome (headless, CHROME_BIN, download folder)
├── support/Steps.java      ✅ step("name", () -> ...) for readable failures (M3.3)
├── components/Header.java  ✅ complete: use it as an example
├── pages/
│   ├── BasePage.java       ✅ base class of every page
│   ├── LoginPage.java      ✏️ M2.2
│   ├── ProductsPage.java   ✏️ M2.2
│   ├── CartPage.java       ✏️ M2.2
│   ├── CheckoutPage.java   ✏️ M2.2
│   └── OrdersPage.java     ✏️ M2.4
├── clients/
│   ├── Types.java          ✅ Jackson records: NewOrder, Order, Paged, Status, OrderFilters
│   ├── ApiClient.java      ✅ base class (RequestSpecification) and getToken()
│   └── OrdersClient.java   ✏️ M2.12
└── data/Generators.java    ✅ uniqueCustomer() and newOrder()
```

A test asks for what it needs and the extension prepares it:

```java
@ExtendWith(StoreExtension.class)
class CartTest {
    @Test
    void addsUpTheTotal(ProductsPage productsPage, CartPage cartPage, WebDriverWait wait) {
        productsPage.add("Thermal mug", "Thermal mug");
        productsPage.header.goToCart();
        wait.until(ExpectedConditions.textToBe(cartPage.total(), "$498 MXN"));
    }
}
```

M3.6 starts a WireMock server inside the test (no extra install). Selenium Manager and WireMock are
downloaded by Maven the first time.

## For instructors

From the repo root, `npm run verify-java` copies the track to a temporary folder, lays
`solutions/src` over `src` and runs every test. It must end with no failures.
As in the other track, for a real group publish a copy without `solutions/`.
