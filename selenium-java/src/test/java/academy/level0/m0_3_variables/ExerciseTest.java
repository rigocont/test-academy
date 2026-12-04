package academy.level0.m0_3_variables;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExerciseTest {
    @Test
    void testUserIsStandard() {
        assertEquals("standard", Exercise.testUser);
    }

    @Test
    void portIs3000() {
        assertEquals(3000, Exercise.port);
    }

    @Test
    void headlessModeIsTrue() {
        assertTrue(Exercise.headlessMode);
    }

    @Test
    void baseUrlUsesThePort() {
        assertEquals("http://localhost:3000", Exercise.baseUrl);
    }

    @Test
    void timeoutMsIs30SecondsInMilliseconds() {
        assertEquals(30_000, Exercise.timeoutMs);
    }

    @Test
    void messageCombinesUserAndUrl() {
        assertEquals("Testing as standard on http://localhost:3000", Exercise.message);
    }
}
