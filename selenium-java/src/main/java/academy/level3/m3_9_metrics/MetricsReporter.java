package academy.level3.m3_9_metrics;

import java.util.List;

// M3.9 Quality metrics with your own reporter (Selenium + Java track)
// A test runner calls a reporter or listener on every event of the run. Here you build the part that
// calculates metrics. The tests pass it fake objects, so you do not need to run a real suite to test it.
//   mvn test -Dtest='academy/level3/m3_9_metrics/**'
//
// To use it for real (see the guide): wrap it in a JUnit Platform TestExecutionListener
// (executionFinished receives each test and its result) and register it in
// src/test/resources/META-INF/services/org.junit.platform.launcher.TestExecutionListener.
// Retries come from Surefire: mvn test -Dsurefire.rerunFailingTestsCount=2

public class MetricsReporter {

    /**
     * 1. The runner calls onTestEnd once per ATTEMPT. If a test fails and passes on the retry,
     *    it arrives twice. Count each test once (use the test case as the key of a Map)
     *    and add up the duration of all its attempts.
     */
    public void onTestEnd(TestCaseLike testCase, TestResultLike result) {
        // TODO
    }

    /**
     * 2. Classify each test with testCase.outcome():
     *    EXPECTED → passed, FLAKY → flaky, UNEXPECTED → failed, SKIPPED → skipped.
     *    Round successRate to 1 decimal: Math.round(x * 10) / 10.0
     */
    public Summary summary() {
        // TODO
        return new Summary(0, 0, 0, 0, 0, -1, List.of());
    }
}
