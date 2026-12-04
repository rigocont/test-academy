package academy.level3.m3_1_architecture;

import java.util.concurrent.Callable;

public final class Retry {
    private Retry() {}

    public static <T> T retry(Callable<T> action, int attempts) throws Exception {
        Exception last = null;
        for (int i = 0; i < attempts; i++) {
            try {
                return action.call();
            } catch (Exception e) {
                last = e;
            }
        }
        throw last;
    }
}
