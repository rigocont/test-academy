package academy.level0.m0_5_functions;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

public class Exercise {

    public static boolean isValidEmail(String email) {
        String[] parts = email.split("@", -1);
        if (parts.length != 2) return false;
        String user = parts[0];
        String domain = parts[1];
        return !user.isEmpty() && domain.contains(".") && !domain.startsWith(".") && !domain.endsWith(".");
    }

    public static String formatPrice(int amount) {
        return "$" + String.format("%,d", amount) + " MXN";
    }

    public static double calculateTotal(List<Integer> prices, int discount) {
        int sum = 0;
        for (int price : prices) sum += price;
        return sum * (100 - discount) / 100.0;
    }

    public static double calculateTotal(List<Integer> prices) {
        return calculateTotal(prices, 0);
    }

    public static final BiFunction<String, String, String> testName = (module, testCase) -> "[" + module + "] " + testCase;

    public static List<String> invalidEmails(List<String> emails) {
        List<String> invalid = new ArrayList<>();
        for (String email : emails) {
            if (!isValidEmail(email)) invalid.add(email);
        }
        return invalid;
    }
}
