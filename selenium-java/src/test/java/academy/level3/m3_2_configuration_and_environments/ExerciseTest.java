package academy.level3.m3_2_configuration_and_environments;

import static academy.level3.m3_2_configuration_and_environments.Exercise.loadEnvironment;
import static academy.level3.m3_2_configuration_and_environments.Exercise.maskSecrets;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ExerciseTest {

    @Nested
    class LoadEnvironment {
        @Test
        void withNoValueItUsesLocal() {
            assertEquals(new Environment("local", "http://localhost:3000", 0, true), loadEnvironment(null, Map.of()));
            assertEquals("local", loadEnvironment("", Map.of()).name());
        }

        @Test
        void normalizesTheName() {
            assertEquals("qa", loadEnvironment(" QA ", Map.of()).name());
        }

        @Test
        void stagingDoesNotAllowWrites() {
            assertFalse(loadEnvironment("staging", Map.of()).allowsWrites());
        }

        @Test
        void anUnknownNameFailsWithAUsefulMessage() {
            IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> loadEnvironment("prod", Map.of()));
            assertEquals("Unknown environment: \"prod\". Use: local, dev, qa, staging", error.getMessage());
        }

        @Test
        void baseUrlOverridesTheUrl() {
            assertEquals("http://localhost:4000", loadEnvironment("qa", Map.of("BASE_URL", "http://localhost:4000")).baseUrl());
        }

        @Test
        void inCiLocalRetriesOnce() {
            assertEquals(1, loadEnvironment("local", Map.of("CI", "true")).retries());
            assertEquals(2, loadEnvironment("qa", Map.of("CI", "true")).retries());
        }
    }

    @Test
    void maskSecretsKeepsOnlyTheLast4Characters() {
        assertEquals(
                Map.of("ENVIRONMENT", "qa", "API_TOKEN", "****abcd", "db_password", "****", "ClientSecret", "****9999"),
                maskSecrets(Map.of("ENVIRONMENT", "qa", "API_TOKEN", "tk-1234abcd", "db_password", "abc", "ClientSecret", "zzzz9999")));
    }
}
