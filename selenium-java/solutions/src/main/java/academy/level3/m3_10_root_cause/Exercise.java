package academy.level3.m3_10_root_cause;

import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class Exercise {

    public enum FailureType { LOCATOR, TIMEOUT, ASSERTION, NETWORK, SERVER, UNKNOWN }

    public record Group(FailureType type, int count) {}

    // LinkedHashMap keeps the order of the rules: the first one that matches wins.
    private static final Map<FailureType, Pattern> RULES = new LinkedHashMap<>();

    static {
        RULES.put(FailureType.NETWORK, rule("net::ERR_|ECONNREFUSED|Connection refused"));
        RULES.put(FailureType.SERVER, rule("(but was <|status:?\\s*)5\\d\\d\\b"));
        RULES.put(FailureType.LOCATOR, rule("no such element|NoSuchElementException|Unable to locate element"));
        RULES.put(FailureType.TIMEOUT, rule("TimeoutException|timed out"));
        RULES.put(FailureType.ASSERTION, rule("expected: <|expectation failed|AssertionFailedError"));
    }

    private static Pattern rule(String regex) {
        return Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
    }

    public static FailureType classifyFailure(String message) {
        return RULES.entrySet().stream()
                .filter(e -> e.getValue().matcher(message).find())
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(FailureType.UNKNOWN);
    }

    public static List<Group> groupFailures(List<String> messages) {
        Map<FailureType, Integer> counts = new EnumMap<>(FailureType.class);
        for (String message : messages) counts.merge(classifyFailure(message), 1, Integer::sum);
        return counts.entrySet().stream()
                .map(e -> new Group(e.getKey(), e.getValue()))
                .sorted(Comparator.comparingInt(Group::count).reversed().thenComparing(g -> g.type().name()))
                .toList();
    }
}
