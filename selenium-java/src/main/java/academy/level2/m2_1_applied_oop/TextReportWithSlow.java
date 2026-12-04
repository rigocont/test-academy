package academy.level2.m2_1_applied_oop;

import java.util.List;

/**
 * 4. Overriding: a text report that also lists the slow tests (more than `limitMs`).
 *    Use super.format() and append at the end: " | slow: name1, name2"
 *    If there are no slow tests, return the same as TextReport.
 */
public class TextReportWithSlow extends TextReport {
    private final long limitMs;

    public TextReportWithSlow(String title, long limitMs) {
        super(title);
        this.limitMs = limitMs;
    }

    @Override
    public String format(List<Result> results) {
        // TODO
        return "";
    }
}
