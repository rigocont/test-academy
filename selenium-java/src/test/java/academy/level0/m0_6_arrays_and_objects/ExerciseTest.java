package academy.level0.m0_6_arrays_and_objects;

import static academy.level0.m0_6_arrays_and_objects.Exercise.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExerciseTest {

    @Test
    void namesReturnsOneNamePerProduct() {
        List<String> result = names(PRODUCTS);
        assertEquals(6, result.size());
        assertEquals("Travel backpack", result.get(0));
    }

    @Test
    void upToPriceFiltersByMaximumPriceBoundaryIncluded() {
        List<Integer> ids = upToPrice(PRODUCTS, 459).stream().map(Product::id).toList();
        assertEquals(List.of(2, 4, 6), ids);
    }

    @Test
    void findByIdFindsAndAlsoReturnsEmpty() {
        assertEquals("Wireless headphones", findById(PRODUCTS, 3).map(Product::name).orElse(null));
        assertTrue(findById(PRODUCTS, 99).isEmpty());
    }

    @Test
    void categoryNamesFiltersAndSorts() {
        assertEquals(List.of("Desk lamp", "Thermal mug"), categoryNames(PRODUCTS, "home"));
        assertEquals(List.of(), categoryNames(PRODUCTS, "toys"));
    }

    @Test
    void createUserBuildsTheEmailAndUsesTheDefaultRole() {
        assertEquals(new User("Ana", "ana@example.com", "qa"), createUser("Ana"));
        assertEquals("admin", createUser("Luis", "admin").role());
    }
}
