package academy.level0.m0_4_conditionals_and_loops;

import static academy.level0.m0_4_conditionals_and_loops.Exercise.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ExerciseTest {

    @ParameterizedTest(name = "{0} is {1}")
    @CsvSource({"200, success", "204, success", "301, redirect", "404, client-error", "500, server-error", "100, unknown"})
    void classifyStatusGroupsTheCodes(int code, String expected) {
        assertEquals(expected, classifyStatus(code));
    }

    @Nested
    class IsValidAgeBoundaryValues {
        @Test void seventeenIsNotValid() { assertFalse(isValidAge(17)); }
        @Test void eighteenIsValid() { assertTrue(isValidAge(18)); }
        @Test void ninetyNineIsValid() { assertTrue(isValidAge(99)); }
        @Test void oneHundredIsNotValid() { assertFalse(isValidAge(100)); }
    }

    @Test
    void countPassedCountsOnlyPassed() {
        assertEquals(2, countPassed(List.of("passed", "failed", "passed", "skipped")));
        assertEquals(0, countPassed(List.of()));
    }

    @Test
    void browserNameTranslatesTheBrowsers() {
        assertEquals("Chrome", browserName("chrome"));
        assertEquals("Firefox", browserName("firefox"));
        assertEquals("Safari", browserName("safari"));
        assertEquals("Not supported", browserName("ie"));
    }

    @Test
    void generateCasesCreatesNNames() {
        assertEquals(List.of("Case 1", "Case 2", "Case 3"), generateCases(3));
        assertEquals(List.of(), generateCases(0));
    }
}
