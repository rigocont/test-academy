package academy.level0.m0_7_classes;

import java.util.ArrayList;
import java.util.List;

// M0.7 Basic classes (Selenium + Java track)
// A class brings together data (fields) and actions (methods).
// In Level 2 you will use this very same thing to build Page Objects.
// Run the tests with:  mvn test -Dtest='academy/level0/m0_7_classes/**'

public class Cart {

    /** One line of the cart. Already done. */
    public static class Item {
        public final String name;
        public final int price;
        public int quantity;

        public Item(String name, int price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
    }

    // The item list starts empty. It is private: it only changes through the methods.
    private final List<Item> items = new ArrayList<>();

    /**
     * 1. Adds an item. If there is already one with the same name,
     *    just add 1 to its quantity instead of adding it again.
     */
    public void add(String name, int price) {
        // TODO
    }

    /** 2. Removes the item with that name (all of its units). Tip: items.removeIf(...). */
    public void remove(String name) {
        // TODO
    }

    /** 3. Total units in the cart (sum of quantities). */
    public int totalQuantity() {
        // TODO
        return -1;
    }

    /** 4. Total to pay: sum of price × quantity. */
    public int total() {
        // TODO
        return -1;
    }

    /** 5. Leaves the cart empty. */
    public void empty() {
        // TODO
    }

    /** Already done: returns a copy of the list so it can be checked. */
    public List<Item> list() {
        return items.stream().map(i -> new Item(i.name, i.price, i.quantity)).toList();
    }
}
