package academy.level3.m3_3_scale_and_stability;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Exercise {

    public record MeasuredTest(String name, long durationMs) {}

    public enum Classification { STABLE, FLAKY, BROKEN, NO_DATA }

    public static List<List<String>> splitIntoShards(List<MeasuredTest> tests, int shards) {
        if (shards < 1) throw new IllegalArgumentException("At least 1 shard is needed");
        long[] totals = new long[shards];
        List<List<String>> groups = new ArrayList<>();
        for (int i = 0; i < shards; i++) groups.add(new ArrayList<>());
        List<MeasuredTest> sorted = tests.stream()
                .sorted(Comparator.comparingLong(MeasuredTest::durationMs).reversed())
                .toList(); // a new list: the original is not touched
        for (MeasuredTest test : sorted) {
            int smallest = 0;
            for (int i = 1; i < shards; i++) if (totals[i] < totals[smallest]) smallest = i;
            totals[smallest] += test.durationMs();
            groups.get(smallest).add(test.name());
        }
        return groups;
    }

    public static Classification classifyTest(List<Boolean> history) {
        if (history.isEmpty()) return Classification.NO_DATA;
        if (history.stream().allMatch(passed -> passed)) return Classification.STABLE;
        if (history.stream().noneMatch(passed -> passed)) return Classification.BROKEN;
        return Classification.FLAKY;
    }

    public static double flakinessRate(Map<String, List<Boolean>> histories) {
        List<Classification> withData = histories.values().stream()
                .map(Exercise::classifyTest)
                .filter(c -> c != Classification.NO_DATA)
                .toList();
        if (withData.isEmpty()) return 0;
        long flaky = withData.stream().filter(c -> c == Classification.FLAKY).count();
        return Math.round(flaky * 1000.0 / withData.size()) / 10.0;
    }
}
