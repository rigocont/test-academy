package academy.level3.m3_9_metrics;

/** One ATTEMPT of a test. A test that is retried has several. Already complete. */
public record TestResultLike(long durationMs, Status status, int retry) {
    public enum Status { PASSED, FAILED, TIMED_OUT, SKIPPED, INTERRUPTED }
}
