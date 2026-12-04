package academy.level3.m3_1_architecture;

import java.util.List;

// M3.1 Framework architecture: patterns and advanced OOP (Selenium + Java track)
// Files: OrderBuilder (this one), Retry, Repository and UsersRepository.
//   mvn test -Dtest='academy/level3/m3_1_architecture/**'

/**
 * 1. Builder pattern: builds readable test data with valid default values.
 *
 *      NewOrder order = new OrderBuilder().forCustomer("Ana").withProduct(4, 2).build();
 *
 *    - Default values: customer "QA Customer", zip "06600", no products.
 *    - Each method returns `this` so calls can be chained.
 *    - withProduct() accumulates lines; if the same id is added twice, it adds up the quantity.
 *      withProduct(id) without a quantity adds 1.
 *    - build() throws IllegalStateException("The order needs at least one product") if there are no
 *      products, and returns an order that does not change if you keep using the builder afterwards.
 */
public class OrderBuilder {

    public OrderBuilder forCustomer(String customer) {
        // TODO
        return this;
    }

    public OrderBuilder withZip(String zip) {
        // TODO
        return this;
    }

    public OrderBuilder withProduct(int id) {
        return withProduct(id, 1);
    }

    public OrderBuilder withProduct(int id, int quantity) {
        // TODO
        return this;
    }

    public NewOrder build() {
        // TODO
        return new NewOrder("", "", List.of());
    }
}
