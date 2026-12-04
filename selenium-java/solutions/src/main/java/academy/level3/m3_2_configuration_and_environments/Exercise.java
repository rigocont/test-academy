package academy.level3.m3_2_configuration_and_environments;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class Exercise {

    public static final Map<String, Environment> ENVIRONMENTS = new LinkedHashMap<>();

    static {
        ENVIRONMENTS.put("local", new Environment("local", "http://localhost:3000", 0, true));
        ENVIRONMENTS.put("dev", new Environment("dev", "https://dev.qa-store.example", 1, true));
        ENVIRONMENTS.put("qa", new Environment("qa", "https://qa.qa-store.example", 2, true));
        ENVIRONMENTS.put("staging", new Environment("staging", "https://staging.qa-store.example", 2, false));
    }

    private static final Pattern SENSITIVE = Pattern.compile("TOKEN|PASSWORD|SECRET", Pattern.CASE_INSENSITIVE);

    public static Environment loadEnvironment(String value, Map<String, String> variables) {
        String name = value == null || value.isBlank() ? "local" : value.trim().toLowerCase();
        Environment base = ENVIRONMENTS.get(name);
        if (base == null) {
            throw new IllegalArgumentException(
                    "Unknown environment: \"" + value + "\". Use: " + String.join(", ", ENVIRONMENTS.keySet()));
        }
        String baseUrl = variables.getOrDefault("BASE_URL", "");
        int retries = name.equals("local") && "true".equals(variables.get("CI")) ? 1 : base.retries();
        return new Environment(name, baseUrl.isEmpty() ? base.baseUrl() : baseUrl, retries, base.allowsWrites());
    }

    public static Map<String, String> maskSecrets(Map<String, String> variables) {
        Map<String, String> result = new LinkedHashMap<>();
        variables.forEach((key, value) -> {
            if (!SENSITIVE.matcher(key).find()) result.put(key, value);
            else result.put(key, value.length() <= 4 ? "****" : "****" + value.substring(value.length() - 4));
        });
        return result;
    }
}
