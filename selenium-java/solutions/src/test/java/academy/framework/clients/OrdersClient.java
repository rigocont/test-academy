package academy.framework.clients;

import academy.framework.clients.Types.NewOrder;
import academy.framework.clients.Types.Order;
import academy.framework.clients.Types.OrderFilters;
import academy.framework.clients.Types.Paged;
import academy.framework.clients.Types.Status;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import java.util.Map;

public class OrdersClient extends ApiClient {

    public OrdersClient(String token) {
        super(token);
    }

    public Response list(OrderFilters filters) {
        return request().queryParams(filters.asQueryParams()).when().get("/api/orders");
    }

    public Response getOne(int id) {
        return request().when().get("/api/orders/" + id);
    }

    public Response create(NewOrder order) {
        return request().body(order).when().post("/api/orders");
    }

    public Response changeStatus(int id, Status status) {
        return request().body(Map.of("status", status)).when().patch("/api/orders/" + id);
    }

    public Response updateNotes(int id, String notes) {
        return request().body(Map.of("notes", notes)).when().put("/api/orders/" + id + "/notes");
    }

    public Response remove(int id) {
        return request().when().delete("/api/orders/" + id);
    }

    public Order createOk(NewOrder order) {
        return create(order).then().log().ifValidationFails().statusCode(201).extract().as(Order.class);
    }

    public Paged<Order> listOk(OrderFilters filters) {
        return list(filters).then().log().ifValidationFails().statusCode(200).extract().as(new TypeRef<Paged<Order>>() {});
    }

    public Order changeStatusOk(int id, Status status) {
        return changeStatus(id, status).then().log().ifValidationFails().statusCode(200).extract().as(Order.class);
    }
}
