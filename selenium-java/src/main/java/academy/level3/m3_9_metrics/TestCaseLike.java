package academy.level3.m3_9_metrics;

import java.util.List;

/** What the reporter uses from a test: its name path and its final outcome. Already complete. */
public interface TestCaseLike {
    enum Outcome { EXPECTED, UNEXPECTED, FLAKY, SKIPPED }

    /** For example ["", "level-3", "StoreTest", "checkout"]. Can contain empty parts. */
    List<String> titlePath();

    Outcome outcome();
}
