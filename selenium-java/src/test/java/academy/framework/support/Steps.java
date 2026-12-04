package academy.framework.support;

import java.util.concurrent.Callable;

/**
 * Named steps for long tests (M3.3). Already complete.
 *
 * <p>In a report with 500 tests, "expected: &lt;200&gt; but was: &lt;409&gt;" says nothing. Wrapped in a
 * step, the failure says which business step broke: "Step "pay order" failed: expected ...".
 * The Java version of Playwright's test.step().
 *
 * <pre>
 *   int id = step("create order", () -&gt; orders.createOk(newOrder()).id());
 *   step("pay order", () -&gt; orders.changeStatusOk(id, Status.PAID));
 * </pre>
 */
public final class Steps {
    private Steps() {}

    public static <T> T step(String name, Callable<T> action) {
        System.out.println("  step: " + name);
        try {
            return action.call();
        } catch (AssertionError | Exception e) {
            throw new AssertionError("Step \"" + name + "\" failed: " + e.getMessage(), e);
        }
    }

    public static void step(String name, Runnable action) {
        step(name, () -> {
            action.run();
            return null;
        });
    }
}
