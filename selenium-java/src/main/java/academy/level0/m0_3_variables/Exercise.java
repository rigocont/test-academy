package academy.level0.m0_3_variables;

// M0.3 Variables and types (Selenium + Java track)
// Fill in each variable with the value the comment asks for.
// Run the tests with:  mvn test -Dtest='academy/level0/m0_3_variables/**'

public class Exercise {
    // 1. The name of the store's test user: "standard"
    public static String testUser = "";

    // 2. The port where the practice store runs: 3000
    public static int port = 0;

    // 3. Do the tests run in headless mode? It must be true.
    public static boolean headlessMode = false;

    // 4. The base URL, built by joining "http://localhost:" and `port` (use + or String.format):
    //    "http://localhost:3000"
    public static String baseUrl = "";

    // 5. The maximum wait time in seconds (30) converted to milliseconds.
    static final int TIMEOUT_SECONDS = 30;
    public static int timeoutMs = 0;

    // 6. A message built from `testUser` and `baseUrl`:
    //    "Testing as standard on http://localhost:3000"
    public static String message = "";
}
