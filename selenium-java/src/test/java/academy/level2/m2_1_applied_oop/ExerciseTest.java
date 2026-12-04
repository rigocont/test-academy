package academy.level2.m2_1_applied_oop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ExerciseTest {
    static final List<Result> RESULTS = List.of(
            new Result("successful login", Status.PASSED, 800),
            new Result("checkout", Status.FAILED, 4200),
            new Result("search", Status.PASSED, 3100),
            new Result("sales report", Status.SKIPPED, 0));

    @Test
    void textReportSummarizesTheResults() {
        assertEquals("Smoke: 2 passed, 1 failed, 1 skipped", new TextReport("Smoke").format(RESULTS));
    }

    @Test
    void jsonReportIncludesSummaryAndFailedTests() throws Exception {
        Map<?, ?> json = new ObjectMapper().readValue(new JsonReport("Smoke").format(RESULTS), Map.class);
        assertEquals(Map.of(
                "title", "Smoke",
                "summary", Map.of("passed", 2, "failed", 1, "skipped", 1),
                "failedTests", List.of("checkout")), json);
    }

    @Test
    void textReportWithSlowOverridesFormatAndReusesTheParentOne() {
        TextReportWithSlow report = new TextReportWithSlow("Smoke", 3000);
        assertEquals("Smoke: 2 passed, 1 failed, 1 skipped | slow: checkout, search", report.format(RESULTS));
        assertEquals("Smoke: 1 passed, 0 failed, 0 skipped", report.format(RESULTS.subList(0, 1)));
        assertInstanceOf(TextReport.class, report);
        assertInstanceOf(Report.class, report);
    }

    @Nested
    class RunComposition {
        @Test
        void usesTheFormatItReceives() throws Exception {
            Run text = new Run(new TextReport("Regression"));
            Run json = new Run(new JsonReport("Regression"));
            for (Result r : RESULTS) {
                text.record(r);
                json.record(r);
            }
            assertTrue(text.generateReport().contains("Regression: 2 passed"), text.generateReport());
            Map<?, ?> parsed = new ObjectMapper().readValue(json.generateReport(), Map.class);
            assertEquals(List.of("checkout"), parsed.get("failedTests"));
        }

        @Test
        void succeededIsFalseIfSomethingFailed() {
            Run run = new Run(new TextReport("X"));
            run.record(RESULTS.get(0));
            assertTrue(run.succeeded());
            run.record(RESULTS.get(1));
            assertFalse(run.succeeded());
        }

        @Test
        void resultsReturnsACopy() {
            Run run = new Run(new TextReport("X"));
            run.record(RESULTS.get(0));
            List<Result> copy = run.results();
            assertEquals(1, copy.size());
            // Either the copy cannot be changed, or changing it does not touch the run.
            try {
                copy.add(RESULTS.get(1));
            } catch (UnsupportedOperationException expected) {
                // List.copyOf returns an unmodifiable list: also fine.
            }
            assertEquals(1, run.results().size());
            assertTrue(run.succeeded());
        }
    }
}
