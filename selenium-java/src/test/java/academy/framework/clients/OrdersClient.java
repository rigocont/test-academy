package academy.framework.clients;

import static academy.support.Unsolved.unsolved;

import academy.framework.clients.Types.NewOrder;
import academy.framework.clients.Types.Order;
import academy.framework.clients.Types.OrderFilters;
import academy.framework.clients.Types.Paged;
import academy.framework.clients.Types.Status;
import io.restassured.response.Response;

// M2.12: complete this API client.
// The methods that return Response do not check anything: that way tests can check errors.
// The methods ending in "Ok" check the expected code and return the body already typed:
//   request().body(order).when().post("/api/orders").then().statusCode(201).extract().as(Order.class)
// For a generic type such as Paged<Order>, use .as(new TypeRef<Paged<Order>>() {}).

public class OrdersClient extends ApiClient {

    public OrdersClient(String token) {
        super(token);
    }

    /** GET /api/orders with the filters as query params (filters.asQueryParams()). */
    public Response list(OrderFilters filters) {
        return unsolved("OrdersClient.list");
    }

    public Response getOne(int id) {
        return unsolved("OrdersClient.getOne");
    }

    public Response create(NewOrder order) {
        return unsolved("OrdersClient.create");
    }

    /** PATCH /api/orders/:id with { status }. */
    public Response changeStatus(int id, Status status) {
        return unsolved("OrdersClient.changeStatus");
    }

    /** PUT /api/orders/:id/notes with { notes }. */
    public Response updateNotes(int id, String notes) {
        return unsolved("OrdersClient.updateNotes");
    }

    public Response remove(int id) {
        return unsolved("OrdersClient.remove");
    }

    /** Creates the order, checks 201 and returns the created order. */
    public Order createOk(NewOrder order) {
        return unsolved("OrdersClient.createOk");
    }

    /** Lists, checks 200 and returns the page. */
    public Paged<Order> listOk(OrderFilters filters) {
        return unsolved("OrdersClient.listOk");
    }

    /** Changes the status, checks 200 and returns the updated order. */
    public Order changeStatusOk(int id, Status status) {
        return unsolved("OrdersClient.changeStatusOk");
    }
}
