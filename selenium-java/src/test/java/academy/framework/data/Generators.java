package academy.framework.data;

import academy.framework.clients.Types.NewOrder;
import academy.framework.clients.Types.OrderLine;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Test data generators. Already complete.
 *
 * <p>Level 2 rule: tests that run against the same server NEVER modify data that other tests use.
 * Each test creates its own with a unique name and searches only by that name.
 */
public final class Generators {
    private static final AtomicInteger COUNTER = new AtomicInteger();

    private Generators() {}

    /** A customer name that is never repeated across tests or runs. */
    public static String uniqueCustomer(String prefix) {
        String suffix = Long.toString(System.currentTimeMillis(), 36)
                + Long.toString(ProcessHandle.current().pid(), 36)
                + COUNTER.incrementAndGet();
        String name = prefix + " " + suffix;
        return name.length() > 50 ? name.substring(0, 50) : name;
    }

    public static String uniqueCustomer() {
        return uniqueCustomer("QA Customer");
    }

    /** A valid order: unique customer, zip 06600 and 2 thermal mugs ($498). Change it with with...(). */
    public static NewOrder newOrder() {
        return new NewOrder(uniqueCustomer(), "06600", List.of(new OrderLine(4, 2)));
    }
}
