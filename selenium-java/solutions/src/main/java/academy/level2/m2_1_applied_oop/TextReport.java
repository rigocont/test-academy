package academy.level2.m2_1_applied_oop;

import java.util.List;
import java.util.Map;

public class TextReport extends Report {
    public TextReport(String title) {
        super(title);
    }

    @Override
    public String format(List<Result> results) {
        Map<Status, Integer> s = summary(results);
        return "%s: %d passed, %d failed, %d skipped".formatted(
                title, s.get(Status.PASSED), s.get(Status.FAILED), s.get(Status.SKIPPED));
    }
}
