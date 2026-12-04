package academy.level2.m2_1_applied_oop;

import java.util.List;

/**
 * 3. JSON report. format() returns JSON with this shape:
 *      {"title":"...","summary":{"passed":2,"failed":1,"skipped":0},"failedTests":["test name"]}
 *    Build the string yourself (String.format, String.join or a StringBuilder): this exercise has no
 *    JSON library. Keys in lowercase. The test reads it with Jackson, so spaces do not matter.
 */
public class JsonReport extends Report {
    public JsonReport(String title) {
        super(title);
    }

    @Override
    public String format(List<Result> results) {
        // TODO
        return "";
    }
}
