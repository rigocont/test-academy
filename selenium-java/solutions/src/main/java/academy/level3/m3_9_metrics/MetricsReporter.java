package academy.level3.m3_9_metrics;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MetricsReporter {
    private final Map<TestCaseLike, Long> durations = new LinkedHashMap<>();

    public void onTestEnd(TestCaseLike testCase, TestResultLike result) {
        durations.merge(testCase, result.durationMs(), Long::sum);
    }

    public Summary summary() {
        int total = durations.size();
        int passed = count(TestCaseLike.Outcome.EXPECTED);
        int flaky = count(TestCaseLike.Outcome.FLAKY);
        double successRate = total == 0 ? 0 : Math.round((passed + flaky) * 1000.0 / total) / 10.0;
        List<String> slowest = durations.entrySet().stream()
                .sorted(Map.Entry.<TestCaseLike, Long>comparingByValue().reversed())
                .limit(3)
                .map(e -> String.join(" › ", e.getKey().titlePath().stream().filter(p -> !p.isEmpty()).toList()))
                .toList();
        return new Summary(total, passed, count(TestCaseLike.Outcome.UNEXPECTED), flaky,
                count(TestCaseLike.Outcome.SKIPPED), successRate, slowest);
    }

    private int count(TestCaseLike.Outcome outcome) {
        return (int) durations.keySet().stream().filter(c -> c.outcome() == outcome).count();
    }
}
