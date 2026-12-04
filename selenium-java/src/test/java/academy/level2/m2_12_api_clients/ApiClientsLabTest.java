package academy.level2.m2_12_api_clients;

import static academy.framework.data.Generators.newOrder;
import static academy.framework.data.Generators.uniqueCustomer;
import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.framework.StoreExtension;
import academy.framework.clients.OrdersClient;
import academy.framework.clients.Types.Order;
import academy.framework.clients.Types.OrderFilters;
import academy.framework.clients.Types.Paged;
import academy.framework.clients.Types.Status;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

// M2.12 Reusable API utilities (Selenium + Java track)
// These tests ARE ALREADY WRITTEN. Complete academy/framework/clients/OrdersClient.java.
// The `orders` parameter already comes with the token set (StoreExtension).
// Compare with M2.11: here the tests know nothing about paths, headers or JSON.
// No browser is opened: the extension only opens one if a test asks for a page.
//   mvn test -Dtest='academy/level2/m2_12_api_clients/**'

@ExtendWith(StoreExtension.class)
class ApiClientsLabTest {

    @Test
    void createOkReturnsTheTypedOrder(OrdersClient orders) {
        Order order = orders.createOk(newOrder());
        assertEquals(Status.PENDING, order.status());
        assertEquals(498, order.total());
    }

    @Test
    void getAnExistingOrderAndOneThatDoesNotExist(OrdersClient orders) {
        Order order = orders.createOk(newOrder());
        assertEquals(order, orders.getOne(order.id()).as(Order.class));
        assertEquals(404, orders.getOne(999_999).statusCode());
    }

    @Test
    void listOkWithFilters(OrdersClient orders) {
        String customer = uniqueCustomer("List");
        orders.createOk(newOrder().withCustomer(customer));
        orders.createOk(newOrder().withCustomer(customer));
        Paged<Order> page = orders.listOk(new OrderFilters().customer(customer).perPage(1));
        assertEquals(2, page.total());
        assertEquals(1, page.data().size());
        assertEquals(customer, page.data().get(0).customer());
    }

    @Test
    void changeStatusHappyPath(OrdersClient orders) {
        int id = orders.createOk(newOrder()).id();
        orders.changeStatusOk(id, Status.PAID);
        orders.changeStatusOk(id, Status.SHIPPED);
        Order delivered = orders.changeStatusOk(id, Status.DELIVERED);
        assertEquals(Status.DELIVERED, delivered.status());
    }

    @Test
    void changeStatusAnInvalidTransitionReturns409(OrdersClient orders) {
        int id = orders.createOk(newOrder()).id();
        assertEquals(409, orders.changeStatus(id, Status.DELIVERED).statusCode());
    }

    @Test
    void updateNotesAndDelete(OrdersClient orders) {
        int id = orders.createOk(newOrder()).id();
        Order withNotes = orders.updateNotes(id, "Fragile").as(Order.class);
        assertEquals("Fragile", withNotes.notes());
        assertEquals(204, orders.remove(id).statusCode());
    }

    @Test
    void createWithInvalidData(OrdersClient orders) {
        Response response = orders.create(newOrder().withZip("123"));
        assertEquals(400, response.statusCode());
        assertEquals("Zip code must have 5 digits", response.path("error"));
    }
}
