package academy.level0.m0_7_classes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ExerciseTest {

    @Nested
    class CartTests {
        Cart cart;

        // @BeforeEach runs before each test: each one starts with a new cart.
        @BeforeEach
        void newCart() {
            cart = new Cart();
        }

        @Test
        void startsEmpty() {
            assertEquals(0, cart.totalQuantity());
            assertEquals(0, cart.total());
        }

        @Test
        void addingTheSameProductIncreasesTheQuantity() {
            cart.add("Thermal mug", 249);
            cart.add("Thermal mug", 249);
            List<Cart.Item> items = cart.list();
            assertEquals(1, items.size());
            assertEquals("Thermal mug", items.get(0).name);
            assertEquals(2, items.get(0).quantity);
        }

        @Test
        void calculatesQuantityAndTotal() {
            cart.add("Thermal mug", 249);
            cart.add("Thermal mug", 249);
            cart.add("Notebook", 99);
            assertEquals(3, cart.totalQuantity());
            assertEquals(597, cart.total());
        }

        @Test
        void removeDeletesEveryUnitOfTheProduct() {
            cart.add("Thermal mug", 249);
            cart.add("Notebook", 99);
            cart.remove("Thermal mug");
            assertEquals(List.of("Notebook"), cart.list().stream().map(i -> i.name).toList());
        }

        @Test
        void emptyLeavesTheCartAtZero() {
            cart.add("Thermal mug", 249);
            cart.empty();
            assertEquals(0, cart.totalQuantity());
        }
    }

    @Nested
    class UserTests {
        @Test
        void logsInWithTheCorrectPassword() {
            User u = new User("standard", "secret123");
            assertEquals("standard", u.getName());
            assertTrue(u.canLogIn("secret123"));
            assertFalse(u.canLogIn("other"));
        }

        @Test
        void aLockedUserCannotLogIn() {
            User u = new User("locked", "secret123");
            u.lock();
            assertTrue(u.isLocked());
            assertFalse(u.canLogIn("secret123"));
        }
    }
}
