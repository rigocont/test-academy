package academy.level3.m3_10_root_cause;

import static academy.level3.m3_10_root_cause.Exercise.classifyFailure;
import static academy.level3.m3_10_root_cause.Exercise.groupFailures;
import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.level3.m3_10_root_cause.Exercise.FailureType;
import academy.level3.m3_10_root_cause.Exercise.Group;
import java.util.List;
import org.junit.jupiter.api.Test;

class ExerciseTest {
    // Real (trimmed) messages from Selenium, REST Assured and JUnit runs.
    static final String NETWORK = "org.openqa.selenium.WebDriverException: unknown error: net::ERR_CONNECTION_REFUSED\n  (Session info: chrome=131.0)";
    static final String NETWORK_2 = "java.net.ConnectException: Connection refused";
    static final String SERVER = "java.lang.AssertionError: 1 expectation failed.\nExpected status code <200> but was <500>.";
    static final String LOCATOR = "org.openqa.selenium.NoSuchElementException: no such element: Unable to locate element: {\"method\":\"css selector\",\"selector\":\"#buy\"}";
    static final String LOCATOR_2 = "org.openqa.selenium.TimeoutException: Expected condition failed: waiting for visibility of element located by By.id: hello "
            + "(tried for 5 second(s) with 500 milliseconds interval)\nCaused by: org.openqa.selenium.NoSuchElementException: no such element";
    static final String TIMEOUT = "org.openqa.selenium.TimeoutException: Expected condition failed: waiting for text ('Report ready') to be present in element "
            + "located by By.id: status (tried for 5 second(s) with 500 milliseconds interval)";
    static final String ASSERTION = "org.opentest4j.AssertionFailedError: expected: <3> but was: <2>";
    static final String OTHER = "java.lang.NullPointerException: Cannot invoke \"String.length()\" because \"name\" is null";

    @Test
    void classifiesEachType() {
        assertEquals(FailureType.NETWORK, classifyFailure(NETWORK));
        assertEquals(FailureType.NETWORK, classifyFailure(NETWORK_2));
        assertEquals(FailureType.SERVER, classifyFailure(SERVER));
        assertEquals(FailureType.LOCATOR, classifyFailure(LOCATOR));
        assertEquals(FailureType.TIMEOUT, classifyFailure(TIMEOUT));
        assertEquals(FailureType.ASSERTION, classifyFailure(ASSERTION));
        assertEquals(FailureType.UNKNOWN, classifyFailure(OTHER));
    }

    @Test
    void respectsTheOrderOfTheRules() {
        // A TimeoutException, but the cause is that the element does not exist.
        assertEquals(FailureType.LOCATOR, classifyFailure(LOCATOR_2));
        // A 404 is not a server failure.
        assertEquals(FailureType.ASSERTION, classifyFailure("java.lang.AssertionError: 1 expectation failed.\nExpected status code <200> but was <404>."));
    }

    @Test
    void groupsAndSortsByCount() {
        assertEquals(List.of(
                new Group(FailureType.NETWORK, 2),
                new Group(FailureType.ASSERTION, 1),
                new Group(FailureType.TIMEOUT, 1)), groupFailures(List.of(TIMEOUT, NETWORK, ASSERTION, NETWORK_2)));
        assertEquals(List.of(), groupFailures(List.of()));
    }
}
