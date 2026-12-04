package academy.level3.m3_1_architecture;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ExerciseTest {

    @Nested
    class OrderBuilderTest {
        @Test
        void usesDefaultValuesAndChains() {
            NewOrder order = new OrderBuilder().withProduct(4, 2).build();
            assertEquals(new NewOrder("QA Customer", "06600", List.of(new OrderLine(4, 2))), order);
        }

        @Test
        void addsUpQuantitiesOfTheSameProduct() {
            NewOrder order = new OrderBuilder().forCustomer("Ana").withZip("01000")
                    .withProduct(1).withProduct(1, 3).withProduct(2).build();
            assertEquals(new NewOrder("Ana", "01000", List.of(new OrderLine(1, 4), new OrderLine(2, 1))), order);
        }

        @Test
        void withNoProductsItThrowsAnError() {
            IllegalStateException error = assertThrows(IllegalStateException.class, () -> new OrderBuilder().build());
            assertEquals("The order needs at least one product", error.getMessage());
        }

        @Test
        void aBuiltOrderDoesNotChangeIfTheBuilderKeepsGoing() {
            OrderBuilder builder = new OrderBuilder().withProduct(1);
            NewOrder first = builder.build();
            builder.withProduct(1, 5).withProduct(2);
            assertEquals(List.of(new OrderLine(1, 1)), first.products());
            assertEquals(List.of(new OrderLine(1, 6), new OrderLine(2, 1)), builder.build().products());
        }
    }

    @Nested
    class RetryTest {
        @Test
        void returnsTheValueWhenAnAttemptWorks() throws Exception {
            AtomicInteger calls = new AtomicInteger();
            String value = Retry.retry(() -> {
                if (calls.incrementAndGet() < 3) throw new IllegalStateException("failure " + calls.get());
                return "ok";
            }, 3);
            assertEquals("ok", value);
            assertEquals(3, calls.get());
        }

        @Test
        void throwsTheLastErrorIfAllOfThemFail() {
            AtomicInteger calls = new AtomicInteger();
            Exception error = assertThrows(Exception.class, () -> Retry.retry(() -> {
                throw new IllegalStateException("failure " + calls.incrementAndGet());
            }, 2));
            assertEquals("failure 2", error.getMessage());
            assertEquals(2, calls.get());
        }
    }

    @Nested
    class GenericRepository {
        @Test
        void savesGetsAndLists() {
            UsersRepository repo = new UsersRepository();
            repo.save(new User(1, "ana@example.com"));
            repo.save(new User(2, "luis@example.com"));
            assertEquals("luis@example.com", repo.get(2).map(User::email).orElse(null));
            assertEquals(2, repo.all().size());
        }

        @Test
        void validatesWithTheSubclassRule() {
            UsersRepository repo = new UsersRepository();
            IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> repo.save(new User(3, "no-at-sign")));
            assertEquals("Invalid email: no-at-sign", error.getMessage());
            assertEquals(0, repo.all().size());
        }
    }
}
