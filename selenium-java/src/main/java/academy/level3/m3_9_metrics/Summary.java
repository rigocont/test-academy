package academy.level3.m3_9_metrics;

import java.util.List;

/**
 * The metrics of a run. Already complete.
 *
 * @param successRate percentage of tests that passed (including the flaky ones), with 1 decimal. No tests → 0.
 * @param slowest     names (titlePath without empty parts, joined with " › ") of the 3 slowest tests, from slowest down
 */
public record Summary(int total, int passed, int failed, int flaky, int skipped, double successRate, List<String> slowest) {}
