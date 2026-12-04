package academy.level3.m3_1_architecture;

import java.util.concurrent.Callable;

/**
 * 2. Generics: calls `action` up to `attempts` times.
 *    If all of them fail, it throws the LAST exception. It returns the value with its original type.
 *    Useful to prepare data against unstable services; NEVER to hide flaky tests.
 */
public final class Retry {
    private Retry() {}

    public static <T> T retry(Callable<T> action, int attempts) throws Exception {
        // TODO
        return action.call();
    }
}
