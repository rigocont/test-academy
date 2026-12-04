package academy.level2.m2_7_collections_and_data;

import static academy.level2.m2_7_collections_and_data.Exercise.duplicateIds;
import static academy.level2.m2_7_collections_and_data.Exercise.groupByCategory;
import static academy.level2.m2_7_collections_and_data.Exercise.priceDifferences;
import static academy.level2.m2_7_collections_and_data.Exercise.readCsv;
import static academy.level2.m2_7_collections_and_data.Exercise.uniqueCategories;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ExerciseTest {
    static String csv;

    @BeforeAll
    static void readFile() throws Exception {
        csv = Files.readString(Path.of("src/test/resources/data/products.csv"));
    }

    @Test
    void readCsvConvertsTheProductsFile() {
        List<ProductRow> products = readCsv(csv);
        assertEquals(6, products.size());
        assertEquals(new ProductRow(4, "Thermal mug", 249, "home"), products.get(3));
    }

    @Test
    void readCsvIgnoresEmptyLinesAndSpaces() {
        String text = "id, name ,price,category\n\n 7 , Pen , 15 , stationery \n\n";
        assertEquals(List.of(new ProductRow(7, "Pen", 15, "stationery")), readCsv(text));
    }

    @Test
    void groupByCategoryUsesAMap() {
        Map<String, List<ProductRow>> groups = groupByCategory(readCsv(csv));
        assertEquals(List.of("Desk lamp", "Thermal mug"), groups.getOrDefault("home", List.of()).stream().map(ProductRow::name).toList());
        assertEquals(4, groups.size());
        assertEquals(List.of("accessories", "home", "electronics", "stationery"), List.copyOf(groups.keySet()));
    }

    @Test
    void uniqueCategoriesDoesNotRepeat() {
        assertEquals(List.of("accessories", "home", "electronics", "stationery"), uniqueCategories(readCsv(csv)));
    }

    @Test
    void duplicateIdsFindsRepeatedOnes() {
        assertEquals(List.of(1, 3), duplicateIds(List.of(3, 1, 3, 2, 1, 3)));
        assertEquals(List.of(), duplicateIds(List.of(1, 2, 3)));
    }

    @Test
    void priceDifferencesComparesExpectedAgainstReceived() {
        List<ProductRow> expected = readCsv(csv);
        List<ProductRow> received = expected.stream()
                .filter(p -> p.id() != 1)
                .map(p -> p.id() == 4 ? new ProductRow(4, p.name(), 259, p.category()) : p)
                .toList();
        assertEquals(List.of("Travel backpack: not found", "Thermal mug: expected 249, received 259"),
                priceDifferences(expected, received));
    }
}
