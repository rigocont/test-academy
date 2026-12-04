package academy.level3.m3_1_architecture;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrderBuilder {
    private String customer = "QA Customer";
    private String zip = "06600";
    private final Map<Integer, Integer> quantities = new LinkedHashMap<>(); // keeps the order of the products

    public OrderBuilder forCustomer(String customer) {
        this.customer = customer;
        return this;
    }

    public OrderBuilder withZip(String zip) {
        this.zip = zip;
        return this;
    }

    public OrderBuilder withProduct(int id) {
        return withProduct(id, 1);
    }

    public OrderBuilder withProduct(int id, int quantity) {
        quantities.merge(id, quantity, Integer::sum);
        return this;
    }

    public NewOrder build() {
        if (quantities.isEmpty()) throw new IllegalStateException("The order needs at least one product");
        List<OrderLine> lines = quantities.entrySet().stream()
                .map(e -> new OrderLine(e.getKey(), e.getValue()))
                .toList(); // toList() is unmodifiable and OrderLine is a record: the order cannot change
        return new NewOrder(customer, zip, lines);
    }
}
