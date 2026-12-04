package academy.level2.m2_1_applied_oop;

import java.util.List;

/**
 * 2. Text report. format() returns:
 *      "<title>: 2 passed, 1 failed, 0 skipped"
 */
public class TextReport extends Report {
    public TextReport(String title) {
        super(title);
    }

    @Override
    public String format(List<Result> results) {
        // TODO: use summary() and title
        return "";
    }
}
