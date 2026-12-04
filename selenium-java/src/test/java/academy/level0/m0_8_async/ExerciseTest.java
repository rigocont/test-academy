package academy.level0.m0_8_async;

import static academy.level0.m0_8_async.Exercise.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExerciseTest {

    @Test
    void greetUserWaitsForTheApi() {
        assertEquals("Hello, Ana López", greetUser(1));
    }

    @Test
    void fetchTwiceReturnsTwoNames() {
        assertEquals(List.of("Ana López", "Ana López"), fetchTwice());
    }

    @Test
    void nameOrNothingHandlesTheError() {
        assertEquals("Ana López", nameOrNothing(1));
        assertEquals("No user", nameOrNothing(99));
    }

    @Test
    void waitUntilReturnsTrueWhenTheConditionIsMetInTime() {
        long readyAt = System.currentTimeMillis() + 300;
        assertTrue(waitUntil(() -> System.currentTimeMillis() >= readyAt, 1000));
    }

    @Test
    void waitUntilReturnsFalseWhenTimeRunsOut() {
        long start = System.currentTimeMillis();
        assertFalse(waitUntil(() -> false, 300));
        assertTrue(System.currentTimeMillis() - start >= 250);
    }
}
