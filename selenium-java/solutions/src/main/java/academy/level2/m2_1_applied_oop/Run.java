package academy.level2.m2_1_applied_oop;

import java.util.ArrayList;
import java.util.List;

public class Run {
    private final List<Result> list = new ArrayList<>();
    private final Report report;

    public Run(Report report) {
        this.report = report;
    }

    public void record(Result result) {
        list.add(result);
    }

    public List<Result> results() {
        // Result is a record (immutable), so copying the list is enough.
        return List.copyOf(list);
    }

    public String generateReport() {
        return report.format(list);
    }

    public boolean succeeded() {
        return list.stream().noneMatch(r -> r.status() == Status.FAILED);
    }
}
