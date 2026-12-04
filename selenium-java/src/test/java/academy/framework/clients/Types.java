package academy.framework.clients;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Types for the practice store's API. Already complete.
 * Records are turned into JSON (and back) by Jackson, which REST Assured uses for you:
 * {@code .body(order)} sends one and {@code .extract().as(Order.class)} reads one.
 */
public final class Types {
    private Types() {}

    public enum Status {
        PENDING, PAID, SHIPPED, DELIVERED, CANCELLED;

        /** In JSON a status travels in lowercase: "pending". */
        @JsonValue
        public String json() {
            return name().toLowerCase();
        }
    }

    public record OrderLine(int id, int quantity) {}

    /** The body to create an order. The with... methods return a copy with one field changed. */
    public record NewOrder(String customer, String zip, List<OrderLine> products) {
        public NewOrder withCustomer(String customer) {
            return new NewOrder(customer, zip, products);
        }

        public NewOrder withZip(String zip) {
            return new NewOrder(customer, zip, products);
        }

        public NewOrder withProducts(List<OrderLine> products) {
            return new NewOrder(customer, zip, products);
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Order(int id, String customer, String zip, List<OrderLine> products, int total, Status status, String notes) {}

    /** One page of a paginated list. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Paged<T>(List<T> data, int page, int perPage, int total) {}

    public record ApiError(String error) {}

    /** Filters for GET /api/orders. Only the ones you set are sent. */
    public static final class OrderFilters {
        private final Map<String, Object> params = new LinkedHashMap<>();

        public OrderFilters status(Status status) {
            params.put("status", status.json());
            return this;
        }

        public OrderFilters customer(String customer) {
            params.put("customer", customer);
            return this;
        }

        public OrderFilters page(int page) {
            params.put("page", page);
            return this;
        }

        public OrderFilters perPage(int perPage) {
            params.put("perPage", perPage);
            return this;
        }

        public Map<String, Object> asQueryParams() {
            return Map.copyOf(params);
        }
    }
}
