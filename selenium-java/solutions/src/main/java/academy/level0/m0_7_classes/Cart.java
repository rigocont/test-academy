package academy.level0.m0_7_classes;

import java.util.ArrayList;
import java.util.List;

public class Cart {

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

    private final List<Item> items = new ArrayList<>();

    public void add(String name, int price) {
        for (Item item : items) {
            if (item.name.equals(name)) {
                item.quantity++;
                return;
            }
        }
        items.add(new Item(name, price, 1));
    }

    public void remove(String name) {
        items.removeIf(i -> i.name.equals(name));
    }

    public int totalQuantity() {
        int total = 0;
        for (Item item : items) total += item.quantity;
        return total;
    }

    public int total() {
        int total = 0;
        for (Item item : items) total += item.price * item.quantity;
        return total;
    }

    public void empty() {
        items.clear();
    }

    public List<Item> list() {
        return items.stream().map(i -> new Item(i.name, i.price, i.quantity)).toList();
    }
}
