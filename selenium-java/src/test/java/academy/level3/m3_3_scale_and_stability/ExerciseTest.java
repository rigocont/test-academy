package academy.level3.m3_3_scale_and_stability;

import static academy.level3.m3_3_scale_and_stability.Exercise.classifyTest;
import static academy.level3.m3_3_scale_and_stability.Exercise.flakinessRate;
import static academy.level3.m3_3_scale_and_stability.Exercise.splitIntoShards;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import academy.level3.m3_3_scale_and_stability.Exercise.Classification;
import academy.level3.m3_3_scale_and_stability.Exercise.MeasuredTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ExerciseTest {

    @Nested
    class SplitIntoShards {
        @Test
        void balancesTheDurationBetweenGroups() {
            List<MeasuredTest> tests = List.of(
                    new MeasuredTest("a", 50), new MeasuredTest("b", 40), new MeasuredTest("c", 30),
                    new MeasuredTest("d", 20), new MeasuredTest("e", 10));
            assertEquals(List.of(List.of("a", "d", "e"), List.of("b", "c")), splitIntoShards(tests, 2));
        }

        @Test
        void withMoreShardsThanTestsItLeavesEmptyGroups() {
            assertEquals(List.of(List.of("a"), List.of(), List.of()), splitIntoShards(List.of(new MeasuredTest("a", 5)), 3));
        }

        @Test
        void doesNotAccept0Shards() {
            IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> splitIntoShards(List.of(), 0));
            assertEquals("At least 1 shard is needed", error.getMessage());
        }

        @Test
        void doesNotChangeTheOriginalList() {
            List<MeasuredTest> tests = new ArrayList<>(List.of(new MeasuredTest("fast", 1), new MeasuredTest("slow", 9)));
            assertEquals(List.of(List.of("slow", "fast")), splitIntoShards(tests, 1));
            assertEquals("fast", tests.get(0).name());
        }
    }

    @Test
    void classifiesATest() {
        assertEquals(Classification.NO_DATA, classifyTest(List.of()));
        assertEquals(Classification.STABLE, classifyTest(List.of(true, true)));
        assertEquals(Classification.BROKEN, classifyTest(List.of(false, false)));
        assertEquals(Classification.FLAKY, classifyTest(List.of(true, false, true)));
    }

    @Test
    void calculatesTheFlakinessRate() {
        assertEquals(50.0, flakinessRate(Map.of("a", List.of(true), "b", List.of(true, false), "c", List.of())));
        assertEquals(33.3, flakinessRate(Map.of("a", List.of(true), "b", List.of(false), "c", List.of(true, false))));
        assertEquals(0.0, flakinessRate(Map.of()));
    }
}
