package academy.level3.m3_2_configuration_and_environments;

import java.util.LinkedHashMap;
import java.util.Map;

// M3.2 Configuration and environments (Selenium + Java track)
// A framework runs in several environments. The configuration of each one lives in a single place
// and is chosen with an environment variable:  ENVIRONMENT=qa mvn test
// In a real test you would call loadEnvironment(System.getenv("ENVIRONMENT"), System.getenv()).
//   mvn test -Dtest='academy/level3/m3_2_configuration_and_environments/ExerciseTest'

public class Exercise {

    /** The known environments, in this order. Already complete. */
    public static final Map<String, Environment> ENVIRONMENTS = new LinkedHashMap<>();

    static {
        ENVIRONMENTS.put("local", new Environment("local", "http://localhost:3000", 0, true));
        ENVIRONMENTS.put("dev", new Environment("dev", "https://dev.qa-store.example", 1, true));
        ENVIRONMENTS.put("qa", new Environment("qa", "https://qa.qa-store.example", 2, true));
        ENVIRONMENTS.put("staging", new Environment("staging", "https://staging.qa-store.example", 2, false));
    }

    /**
     * 1. Returns the configuration of the requested environment.
     *    - No value (null or "") → "local".
     *    - Accepts uppercase and spaces: " QA " → "qa".
     *    - An unknown name throws IllegalArgumentException with
     *      Unknown environment: "<value>". Use: local, dev, qa, staging
     *    - `variables` allows overrides: BASE_URL changes baseUrl; in local, CI=true makes retries 1.
     */
    public static Environment loadEnvironment(String value, Map<String, String> variables) {
        // TODO
        return new Environment("local", "", -1, true);
    }

    /**
     * 2. Never print secrets in the CI logs.
     *    Mask the values of the keys that contain TOKEN, PASSWORD or SECRET
     *    (case-insensitive), keeping only the last 4 characters: "****ab12".
     *    If the value has 4 characters or fewer, return "****".
     */
    public static Map<String, String> maskSecrets(Map<String, String> variables) {
        // TODO
        return Map.of();
    }
}
