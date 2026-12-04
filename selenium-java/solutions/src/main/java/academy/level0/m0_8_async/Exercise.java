package academy.level0.m0_8_async;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.BooleanSupplier;

public class Exercise {

    public record Person(int id, String name) {}

    public static CompletableFuture<Person> fetchUser(int id) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(200);
            if (id == 1) return new Person(1, "Ana López");
            throw new IllegalArgumentException("User not found");
        });
    }

    public static String greetUser(int id) {
        Person user = fetchUser(id).join();
        return "Hello, " + user.name();
    }

    public static List<String> fetchTwice() {
        String first = fetchUser(1).join().name();
        String second = fetchUser(1).join().name();
        return List.of(first, second);
    }

    public static String nameOrNothing(int id) {
        try {
            return fetchUser(id).join().name();
        } catch (CompletionException e) {
            return "No user";
        }
    }

    public static boolean waitUntil(BooleanSupplier condition, long limitMs) {
        long deadline = System.currentTimeMillis() + limitMs;
        while (System.currentTimeMillis() < deadline) {
            if (condition.getAsBoolean()) return true;
            sleep(50);
        }
        return condition.getAsBoolean();
    }

    static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
