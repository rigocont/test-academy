package academy.level2.m2_1_applied_oop;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

// M2.1 Applied OOP for tests (Selenium + Java track)
// You will build a small test results report generator.
// You practice: abstract classes, inheritance, method overriding, composition and encapsulation.
// Files: Report (this one, complete), TextReport, JsonReport, TextReportWithSlow and Run.
//   mvn test -Dtest='academy/level2/m2_1_applied_oop/**'

/**
 * 1. Abstract base class. summary() is already complete.
 *    Child classes MUST implement format().
 */
public abstract class Report {
    protected final String title;

    protected Report(String title) {
        this.title = title;
    }

    public abstract String format(List<Result> results);

    /** Counts by status (every status appears, even with 0). Already complete. */
    public Map<Status, Integer> summary(List<Result> results) {
        Map<Status, Integer> count = new EnumMap<>(Status.class);
        for (Status status : Status.values()) count.put(status, 0);
        for (Result r : results) count.merge(r.status(), 1, Integer::sum);
        return count;
    }
}
