package academy.level0.m0_5_functions;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

// M0.5 Functions (in Java they are called methods) — Selenium + Java track
// First read the tests in ExerciseTest.java: they tell you what each method is expected to do.
// Run the tests with:  mvn test -Dtest='academy/level0/m0_5_functions/**'

public class Exercise {

    /**
     * 1. Valid if it has exactly one "@", something before it,
     *    and a "." in the domain that is neither at the start nor at the end.
     *    Tip: email.split("@", -1) returns an array with the parts.
     */
    public static boolean isValidEmail(String email) {
        // TODO
        return false;
    }

    /**
     * 2. 1299 → "$1,299 MXN"
     *    Tip: String.format("%,d", amount) adds the commas.
     */
    public static String formatPrice(int amount) {
        // TODO
        return "";
    }

    /**
     * 3. Adds up the prices and applies a percentage discount.
     *    calculateTotal(List.of(100, 200), 10) → 270.0
     */
    public static double calculateTotal(List<Integer> prices, int discount) {
        // TODO
        return -1;
    }

    /**
     * 3b. Java has no default parameters: you write an overload instead.
     *     Without a discount it is 0. Call the method above, do not repeat the logic.
     */
    public static double calculateTotal(List<Integer> prices) {
        // TODO
        return -1;
    }

    /**
     * 4. Lambda (the Java version of an arrow function).
     *    testName.apply("login", "locked user") → "[login] locked user"
     */
    public static final BiFunction<String, String, String> testName = (module, testCase) -> {
        // TODO
        return "";
    };

    /**
     * 5. Challenge: a method that uses other methods.
     *    It receives a list of emails and returns only the invalid ones.
     *    Use isValidEmail inside a loop.
     */
    public static List<String> invalidEmails(List<String> emails) {
        List<String> invalid = new ArrayList<>();
        // TODO
        return invalid;
    }
}
