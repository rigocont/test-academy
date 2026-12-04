package academy.level2.m2_15_test_design;

import static academy.framework.data.Generators.newOrder;
import static academy.support.Unsolved.unsolved;
import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.framework.StoreExtension;
import academy.framework.clients.OrdersClient;
import academy.framework.clients.Types.Status;
import io.restassured.response.Response;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

// M2.15 Applied test design: state transitions and decision tables (Selenium + Java track)
//
// User story: "As the shipping manager I want to change the status of an order
// so that the customer knows where it is."
//
// Acceptance criteria:
//   1. A new order is "pending".
//   2. pending → paid or cancelled.   paid → shipped or cancelled.   shipped → delivered.
//   3. delivered and cancelled are final statuses: they do not change.
//   4. Any other transition answers 409 with "Transition not allowed: <from> → <to>".
//   5. Only pending or cancelled orders can be deleted (409 otherwise).
//
// Before you code, draw the state diagram in guide.md and fill in the transition table.
// Two JUnit 5 tools generate the cases:
//   @TestFactory returns a list of DynamicTest.dynamicTest("name", () -> { ... }), one per pair
//   @ParameterizedTest + @EnumSource(Status.class) runs a test once per status
// The tests use the OrdersClient you completed in M2.12.
//   mvn test -Dtest='academy/level2/m2_15_test_design/**'

@ExtendWith(StoreExtension.class)
class TestDesignLabTest {

    /** Takes a new order to `status` along the shortest valid path. Already complete. */
    static final Map<Status, List<Status>> PATH = Map.of(
            Status.PENDING, List.of(),
            Status.PAID, List.of(Status.PAID),
            Status.SHIPPED, List.of(Status.PAID, Status.SHIPPED),
            Status.DELIVERED, List.of(Status.PAID, Status.SHIPPED, Status.DELIVERED),
            Status.CANCELLED, List.of(Status.CANCELLED));

    static int orderAt(OrdersClient orders, Status status) {
        int id = orders.createOk(newOrder()).id();
        for (Status step : PATH.get(status)) orders.changeStatusOk(id, step);
        return id;
    }

    @Test
    void exampleANewOrderIsPending(OrdersClient orders) {
        assertEquals(Status.PENDING, orders.createOk(newOrder()).status());
    }

    @Test
    void validTransitions(OrdersClient orders) {
        unsolved("turn this into a @TestFactory with one DynamicTest per valid transition, using orderAt() to prepare the starting status");
    }

    @Test
    void invalidTransitions(OrdersClient orders) {
        unsolved("a @TestFactory with one DynamicTest per (from, to) pair that is NOT valid, including itself; check 409 and the message");
    }

    @Test
    void deletionRules(OrdersClient orders) {
        unsolved("decision table: a @ParameterizedTest with @EnumSource(Status.class), 204 if pending or cancelled and 409 otherwise");
    }
}
