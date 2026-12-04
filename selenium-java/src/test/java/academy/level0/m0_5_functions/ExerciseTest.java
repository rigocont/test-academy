package academy.level0.m0_5_functions;

import static academy.level0.m0_5_functions.Exercise.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ExerciseTest {

    @Nested
    class IsValidEmail {
        @Test void acceptsAnaAtExampleCom() { assertTrue(isValidEmail("ana@example.com")); }
        @Test void rejectsWithoutAt() { assertFalse(isValidEmail("anaexample.com")); }
        @Test void rejectsTwoAts() { assertFalse(isValidEmail("ana@@example.com")); }
        @Test void rejectsADomainWithoutADot() { assertFalse(isValidEmail("ana@example")); }
        @Test void rejectsADomainEndingInADot() { assertFalse(isValidEmail("ana@example.")); }
        @Test void rejectsWithoutAUser() { assertFalse(isValidEmail("@example.com")); }
    }

    @Test
    void formatPriceAddsSignCommasAndCurrency() {
        assertEquals("$1,299 MXN", formatPrice(1299));
        assertEquals("$99 MXN", formatPrice(99));
    }

    @Test
    void calculateTotalAddsUpAndAppliesAnOptionalDiscount() {
        assertEquals(300.0, calculateTotal(List.of(100, 200)), 0.001);
        assertEquals(270.0, calculateTotal(List.of(100, 200), 10), 0.001);
        assertEquals(0.0, calculateTotal(List.of()), 0.001);
    }

    @Test
    void testNameBuildsTheNameWithTheModule() {
        assertEquals("[login] locked user", testName.apply("login", "locked user"));
    }

    @Test
    void invalidEmailsReturnsOnlyTheOnesThatFail() {
        assertEquals(List.of("no-at-sign", "luis@example"), invalidEmails(List.of("ana@example.com", "no-at-sign", "luis@example")));
    }
}
