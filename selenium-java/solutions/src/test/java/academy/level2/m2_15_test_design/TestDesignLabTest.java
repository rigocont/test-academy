package academy.level2.m2_15_test_design;

import static academy.framework.data.Generators.newOrder;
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

@ExtendWith(StoreExtension.class)
class TestDesignLabTest {
    static final Map<Status, List<Status>> VALID = Map.of(
            Status.PENDING, List.of(Status.PAID, Status.CANCELLED),
            Status.PAID, List.of(Status.SHIPPED, Status.CANCELLED),
            Status.SHIPPED, List.of(Status.DELIVERED),
            Status.DELIVERED, List.of(),
            Status.CANCELLED, List.of());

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

    @TestFactory
    List<DynamicTest> validTransitions(OrdersClient orders) {
        List<DynamicTest> tests = new ArrayList<>();
        for (Status from : Status.values()) {
            for (Status to : VALID.get(from)) {
                tests.add(DynamicTest.dynamicTest(from.json() + " → " + to.json(), () -> {
                    int id = orderAt(orders, from);
                    assertEquals(to, orders.changeStatusOk(id, to).status());
                }));
            }
        }
        return tests;
    }

    @TestFactory
    List<DynamicTest> invalidTransitions(OrdersClient orders) {
        List<DynamicTest> tests = new ArrayList<>();
        for (Status from : Status.values()) {
            EnumSet<Status> invalid = EnumSet.allOf(Status.class);
            invalid.removeAll(VALID.get(from));
            for (Status to : invalid) {
                tests.add(DynamicTest.dynamicTest(from.json() + " → " + to.json() + " is 409", () -> {
                    int id = orderAt(orders, from);
                    Response response = orders.changeStatus(id, to);
                    assertEquals(409, response.statusCode());
                    assertEquals("Transition not allowed: " + from.json() + " → " + to.json(), response.path("error"));
                }));
            }
        }
        return tests;
    }

    @ParameterizedTest(name = "deleting a {0} order")
    @EnumSource(Status.class)
    void deletionRules(Status status, OrdersClient orders) {
        boolean allowed = status == Status.PENDING || status == Status.CANCELLED;
        int id = orderAt(orders, status);
        assertEquals(allowed ? 204 : 409, orders.remove(id).statusCode());
    }
}
