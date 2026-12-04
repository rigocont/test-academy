package academy.level2.m2_1_applied_oop;

import java.util.List;

public class TextReportWithSlow extends TextReport {
    private final long limitMs;

    public TextReportWithSlow(String title, long limitMs) {
        super(title);
        this.limitMs = limitMs;
    }

    @Override
    public String format(List<Result> results) {
        String base = super.format(results);
        List<String> slow = results.stream().filter(r -> r.durationMs() > limitMs).map(Result::name).toList();
        return slow.isEmpty() ? base : base + " | slow: " + String.join(", ", slow);
    }
}
