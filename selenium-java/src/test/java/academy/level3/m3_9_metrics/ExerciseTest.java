package academy.level3.m3_9_metrics;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.level3.m3_9_metrics.TestCaseLike.Outcome;
import academy.level3.m3_9_metrics.TestResultLike.Status;
import java.util.List;
import org.junit.jupiter.api.Test;

class ExerciseTest {

    /** A fake test case. Each call creates a different one (identity matters, like in a real runner). */
    static TestCaseLike testCase(String title, Outcome outcome) {
        return new TestCaseLike() {
            @Override
            public List<String> titlePath() {
                return List.of("", "level-3", "StoreTest", title);
            }

            @Override
            public Outcome outcome() {
                return outcome;
            }
        };
    }

    static TestResultLike attempt(long durationMs, Status status) {
        return new TestResultLike(durationMs, status, 0);
    }

    @Test
    void withNoTestsTheSummaryIsAllZeros() {
        assertEquals(new Summary(0, 0, 0, 0, 0, 0, List.of()), new MetricsReporter().summary());
    }

    @Test
    void countsEachTestOnlyOnceEvenIfItHasRetries() {
        MetricsReporter reporter = new MetricsReporter();
        TestCaseLike flaky = testCase("payment", Outcome.FLAKY);
        reporter.onTestEnd(flaky, attempt(100, Status.FAILED));
        reporter.onTestEnd(flaky, new TestResultLike(120, Status.PASSED, 1));
        reporter.onTestEnd(testCase("login", Outcome.EXPECTED), attempt(50, Status.PASSED));

        Summary summary = reporter.summary();
        assertEquals(2, summary.total());
        assertEquals(1, summary.flaky());
        assertEquals(1, summary.passed());
    }

    @Test
    void calculatesTheSuccessRateAndClassifies() {
        MetricsReporter reporter = new MetricsReporter();
        reporter.onTestEnd(testCase("a", Outcome.EXPECTED), attempt(10, Status.PASSED));
        reporter.onTestEnd(testCase("b", Outcome.UNEXPECTED), attempt(10, Status.FAILED));
        reporter.onTestEnd(testCase("c", Outcome.SKIPPED), attempt(0, Status.SKIPPED));
        Summary summary = reporter.summary();
        assertEquals(1, summary.passed());
        assertEquals(1, summary.failed());
        assertEquals(1, summary.skipped());
        assertEquals(33.3, summary.successRate());
    }

    @Test
    void listsThe3SlowestByAddingUpTheirAttempts() {
        MetricsReporter reporter = new MetricsReporter();
        TestCaseLike retried = testCase("checkout", Outcome.FLAKY);
        reporter.onTestEnd(testCase("fast", Outcome.EXPECTED), attempt(5, Status.PASSED));
        reporter.onTestEnd(testCase("slow", Outcome.EXPECTED), attempt(900, Status.PASSED));
        reporter.onTestEnd(retried, attempt(600, Status.FAILED));
        reporter.onTestEnd(retried, new TestResultLike(600, Status.PASSED, 1));
        reporter.onTestEnd(testCase("medium", Outcome.EXPECTED), attempt(300, Status.PASSED));
        assertEquals(List.of(
                "level-3 › StoreTest › checkout",
                "level-3 › StoreTest › slow",
                "level-3 › StoreTest › medium"), reporter.summary().slowest());
    }
}
