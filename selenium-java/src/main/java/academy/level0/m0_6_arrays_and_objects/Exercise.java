package academy.level0.m0_6_arrays_and_objects;

import java.util.List;
import java.util.Optional;

// M0.6 Lists and objects (Selenium + Java track)
// Test data is almost always a list of objects. Here you practice
// streams (map, filter, findFirst) with the practice store's products.
// Run the tests with:  mvn test -Dtest='academy/level0/m0_6_arrays_and_objects/**'

public class Exercise {

    /** A record is a small class that only holds data. Java writes the constructor and getters for you. */
    public record Product(int id, String name, int price, String category) {}

    public static final List<Product> PRODUCTS = List.of(
            new Product(1, "Travel backpack", 899, "accessories"),
            new Product(2, "Desk lamp", 459, "home"),
            new Product(3, "Wireless headphones", 1299, "electronics"),
            new Product(4, "Thermal mug", 249, "home"),
            new Product(5, "Mechanical keyboard", 1599, "electronics"),
            new Product(6, "Notebook", 99, "stationery"));

    /** 1. Returns only the names. Use list.stream().map(...).toList(). */
    public static List<String> names(List<Product> list) {
        // TODO
        return List.of();
    }

    /** 2. Returns the products with a price less than or equal to the maximum. Use filter. */
    public static List<Product> upToPrice(List<Product> list, int max) {
        // TODO
        return List.of();
    }

    /** 3. Finds a product by id. If it does not exist it returns Optional.empty(). Use filter and findFirst. */
    public static Optional<Product> findById(List<Product> list, int id) {
        // TODO
        return Optional.empty();
    }

    /** 4. Returns the names in a category, sorted alphabetically. Combine filter, map and sorted. */
    public static List<String> categoryNames(List<Product> list, String category) {
        // TODO
        return List.of();
    }

    /** 5. A test user. */
    public record User(String name, String email, String role) {}

    /**
     * 5. Creates a new test user.
     *    The email is built from the lowercase name: "Ana" → "ana@example.com".
     */
    public static User createUser(String name, String role) {
        // TODO
        return new User("", "", "");
    }

    /** 5b. Overload: the role is "qa" when it is not given. */
    public static User createUser(String name) {
        // TODO
        return new User("", "", "");
    }
}
