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

M0.1, M0.2, M0.9, M1.6, M1.7 and M1.10 are activities: the class guide says what to do in this track.
Levels 2 and 3 for this track are in progress; Level 4 has no code.

## For instructors

From the repo root, `npm run verify-java` copies the track to a temporary folder, lays
`solutions/src` over `src` and runs every test. It must end with no failures.
As in the other track, for a real group publish a copy without `solutions/`.
