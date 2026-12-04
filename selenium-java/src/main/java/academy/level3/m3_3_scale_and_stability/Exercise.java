package academy.level3.m3_3_scale_and_stability;

import java.util.List;
import java.util.Map;

// M3.3 Scale and stability: parallelism, sharding and flaky tests (Selenium + Java track)
//   mvn test -Dtest='academy/level3/m3_3_scale_and_stability/ExerciseTest'

public class Exercise {

    public record MeasuredTest(String name, long durationMs) {}

    public enum Classification { STABLE, FLAKY, BROKEN, NO_DATA }

    /**
     * 1. Split the tests into `shards` groups with a similar total duration.
     *    Algorithm (greedy): sort from slowest to fastest (without changing the list you receive) and
     *    put each test in the group with the LEAST accumulated time (on a tie, the one with the lowest index).
     *    Return a list of `shards` lists with the names.
     *    If shards < 1 throw IllegalArgumentException("At least 1 shard is needed").
     */
    public static List<List<String>> splitIntoShards(List<MeasuredTest> tests, int shards) {
        // TODO
        return List.of();
    }

    /**
     * 2. Classify a test by its run history (true = passed).
     *    - No runs → NO_DATA.
     *    - All passed → STABLE. All failed → BROKEN. A mix → FLAKY.
     */
    public static Classification classifyTest(List<Boolean> history) {
        // TODO
        return Classification.NO_DATA;
    }

    /**
     * 3. Flakiness rate of the suite: percentage of FLAKY tests among the ones
     *    that have data, rounded to 1 decimal. No tests with data → 0.
     *    flakinessRate(Map.of("a", List.of(true), "b", List.of(true, false), "c", List.of())) → 50.0
     */
    public static double flakinessRate(Map<String, List<Boolean>> histories) {
        // TODO
        return -1;
    }
}
