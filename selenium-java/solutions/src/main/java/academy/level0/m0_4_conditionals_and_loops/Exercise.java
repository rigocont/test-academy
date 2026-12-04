package academy.level0.m0_4_conditionals_and_loops;

import java.util.ArrayList;
import java.util.List;

public class Exercise {

    public static String classifyStatus(int code) {
        if (code >= 200 && code <= 299) return "success";
        if (code >= 300 && code <= 399) return "redirect";
        if (code >= 400 && code <= 499) return "client-error";
        if (code >= 500 && code <= 599) return "server-error";
        return "unknown";
    }

    public static boolean isValidAge(int age) {
        return age >= 18 && age <= 99;
    }

    public static int countPassed(List<String> results) {
        int count = 0;
        for (String result : results) {
            if (result.equals("passed")) count++;
        }
        return count;
    }

    public static String browserName(String browser) {
        return switch (browser) {
            case "chrome" -> "Chrome";
            case "firefox" -> "Firefox";
            case "safari" -> "Safari";
            default -> "Not supported";
        };
    }

    public static List<String> generateCases(int count) {
        List<String> cases = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            cases.add("Case " + i);
        }
        return cases;
    }
}
