package academy.level2.m2_1_applied_oop;

import java.util.ArrayList;
import java.util.List;

/**
 * 5. Composition: the run IS NOT a report, it HAS a report.
 *    It stores results with record() and generates the report with the format it was given.
 *    results() returns a COPY so nobody modifies the list from outside (List.copyOf).
 */
public class Run {
    private final List<Result> list = new ArrayList<>();
    private final Report report;

    public Run(Report report) {
        this.report = report;
    }

    public void record(Result result) {
        // TODO
    }

    public List<Result> results() {
        // TODO
        return List.of();
    }

    public String generateReport() {
        // TODO
        return "";
    }

    /** true if no test failed. */
    public boolean succeeded() {
        // TODO
        return false;
    }
}
