package academy.level0.m0_6_arrays_and_objects;

import java.util.List;
import java.util.Optional;

public class Exercise {

    public record Product(int id, String name, int price, String category) {}

    public static final List<Product> PRODUCTS = List.of(
            new Product(1, "Travel backpack", 899, "accessories"),
            new Product(2, "Desk lamp", 459, "home"),
            new Product(3, "Wireless headphones", 1299, "electronics"),
            new Product(4, "Thermal mug", 249, "home"),
            new Product(5, "Mechanical keyboard", 1599, "electronics"),
            new Product(6, "Notebook", 99, "stationery"));

    public static List<String> names(List<Product> list) {
        return list.stream().map(Product::name).toList();
    }

    public static List<Product> upToPrice(List<Product> list, int max) {
        return list.stream().filter(p -> p.price() <= max).toList();
    }

    public static Optional<Product> findById(List<Product> list, int id) {
        return list.stream().filter(p -> p.id() == id).findFirst();
    }

    public static List<String> categoryNames(List<Product> list, String category) {
        return list.stream().filter(p -> p.category().equals(category)).map(Product::name).sorted().toList();
    }

    public record User(String name, String email, String role) {}

    public static User createUser(String name, String role) {
        return new User(name, name.toLowerCase() + "@example.com", role);
    }

    public static User createUser(String name) {
        return createUser(name, "qa");
    }
}
