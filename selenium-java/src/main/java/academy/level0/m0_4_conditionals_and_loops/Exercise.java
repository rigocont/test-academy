package academy.level0.m0_4_conditionals_and_loops;

import java.util.ArrayList;
import java.util.List;

// M0.4 Conditionals and loops (Selenium + Java track)
// Complete the body of each method. Do not change the names or the parameters.
// Run the tests with:  mvn test -Dtest='academy/level0/m0_4_conditionals_and_loops/**'

public class Exercise {

    /**
     * 1. Classifies an HTTP status code.
     *    200–299 → "success", 300–399 → "redirect", 400–499 → "client-error",
     *    500–599 → "server-error", anything else → "unknown".
     */
    public static String classifyStatus(int code) {
        // TODO
        return "";
    }

    /**
     * 2. Validates the age on a sign-up form (boundary values).
     *    It is valid if it is between 18 and 99, both included.
     */
    public static boolean isValidAge(int age) {
        // TODO
        return false;
    }

    /**
     * 3. Counts how many tests passed in a list of results.
     *    Example: ["passed", "failed", "passed"] → 2
     *    Use an enhanced for loop: for (String result : results).
     *    Compare text with .equals(), never with ==.
     */
    public static int countPassed(List<String> results) {
        // TODO
        return -1;
    }

    /**
     * 4. Returns the browser name for a WebDriver browser id using switch.
     *    "chrome" → "Chrome", "firefox" → "Firefox", "safari" → "Safari",
     *    anything else → "Not supported".
     */
    public static String browserName(String browser) {
        // TODO
        return "";
    }

    /**
     * 5. Generates the names of N test cases using a classic for loop.
     *    generateCases(3) → ["Case 1", "Case 2", "Case 3"]
     */
    public static List<String> generateCases(int count) {
        List<String> cases = new ArrayList<>();
        // TODO
        return cases;
    }
}
