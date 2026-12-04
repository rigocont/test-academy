package academy.level3.m3_10_root_cause;

import java.util.List;

// M3.10 Root cause analysis: classify first, then investigate (Selenium + Java track)
// When CI wakes up with 40 failures, grouping them by type tells you where to start.
//   mvn test -Dtest='academy/level3/m3_10_root_cause/**'

public class Exercise {

    public enum FailureType { LOCATOR, TIMEOUT, ASSERTION, NETWORK, SERVER, UNKNOWN }

    public record Group(FailureType type, int count) {}

    /**
     * 1. Classify the failure message of a Selenium, REST Assured or JUnit test. Check in this order
     *    (the first one that matches wins, case-insensitive; java.util.regex.Pattern with CASE_INSENSITIVE):
     *    - NETWORK:   net::ERR_   or   ECONNREFUSED   or   Connection refused
     *    - SERVER:    a 5xx status, as REST Assured writes it ("but was <500>") or "status 503"
     *    - LOCATOR:   "no such element"  or  "NoSuchElementException"  or  "Unable to locate element"
     *    - TIMEOUT:   "TimeoutException"  or  "timed out"
     *    - ASSERTION: "expected: <"  or  "expectation failed"  or  "AssertionFailedError"
     *    - if nothing matches: UNKNOWN
     */
    public static FailureType classifyFailure(String message) {
        // TODO
        return FailureType.UNKNOWN;
    }

    /**
     * 2. Group failures and return the types sorted by count (highest first).
     *    Ties: alphabetical order of the type's name.
     *    groupFailures(List.of("net::ERR_FAILED", "TimeoutException", "net::ERR_ABORTED"))
     *      → [Group(NETWORK, 2), Group(TIMEOUT, 1)]
     */
    public static List<Group> groupFailures(List<String> messages) {
        // TODO
        return List.of();
    }
}
