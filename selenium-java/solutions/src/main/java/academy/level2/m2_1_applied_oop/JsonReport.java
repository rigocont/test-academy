package academy.level2.m2_1_applied_oop;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class JsonReport extends Report {
    public JsonReport(String title) {
        super(title);
    }

    @Override
    public String format(List<Result> results) {
        Map<Status, Integer> s = summary(results);
        String failed = results.stream()
                .filter(r -> r.status() == Status.FAILED)
                .map(r -> quote(r.name()))
                .collect(Collectors.joining(","));
        return "{\"title\":%s,\"summary\":{\"passed\":%d,\"failed\":%d,\"skipped\":%d},\"failedTests\":[%s]}".formatted(
                quote(title), s.get(Status.PASSED), s.get(Status.FAILED), s.get(Status.SKIPPED), failed);
    }

    private static String quote(String text) {
        return "\"" + text.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }
}
