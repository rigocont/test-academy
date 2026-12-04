package academy.level0.m0_8_async;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;

// M0.8 Asynchrony and waiting (Selenium + Java track)
// The browser and APIs take time to respond. In Java a result that arrives later is a
// CompletableFuture: if you use it without waiting for it (join), you get the "box", not the value.
// Selenium calls are synchronous, but the PAGE keeps changing after each call: that is why
// you wait for conditions (WebDriverWait). Exercise 4 builds that wait by hand.
// Run the tests with:  mvn test -Dtest='academy/level0/m0_8_async/**'

public class Exercise {

    public record Person(int id, String name) {}

    /** Simulates a slow API. It is already done, do not change it. */
    public static CompletableFuture<Person> fetchUser(int id) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(200);
            if (id == 1) return new Person(1, "Ana López");
            throw new IllegalArgumentException("User not found");
        });
    }

    /**
     * 1. BUG TO FIX: this method returns something like
     *    "Hello, java.util.concurrent.CompletableFuture@1a2b3c". Fix it so it returns "Hello, Ana López".
     */
    public static String greetUser(int id) {
        CompletableFuture<Person> user = fetchUser(id); // ← the value is not here yet
        return "Hello, " + user;
    }

    /**
     * 2. Fetches user 1 twice, one after the other,
     *    and returns both names in a list.
     */
    public static List<String> fetchTwice() {
        // TODO
        return List.of();
    }

    /**
     * 3. If the user does not exist, join() throws a CompletionException.
     *    Use try/catch to return "No user" in that case, or the name if it exists.
     */
    public static String nameOrNothing(int id) {
        // TODO
        return "";
    }

    /**
     * 4. Waits until `condition.getAsBoolean()` is true, checking every 50 ms,
     *    for at most `limitMs`. Returns true if it was met and false if time ran out.
     *    This is how Selenium's WebDriverWait works inside.
     *    Tip: sleep(50) waits 50 ms and System.currentTimeMillis() gives the current time.
     */
    public static boolean waitUntil(BooleanSupplier condition, long limitMs) {
        // TODO
        return false;
    }

    /** Already done: Thread.sleep without the checked exception. */
    static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
