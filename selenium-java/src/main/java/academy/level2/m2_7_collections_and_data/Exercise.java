package academy.level2.m2_7_collections_and_data;

import java.util.List;
import java.util.Map;

// M2.7 Collections and data (Selenium + Java track)
// Read test data from files and organize it with Map and Set.
//   mvn test -Dtest='academy/level2/m2_7_collections_and_data/**'

public class Exercise {

    /**
     * 1. Converts a CSV with a header into rows.
     *    - The first line holds the column names (do not assume their order: look them up).
     *    - Ignore empty lines and spaces around each value.
     *    - id and price are converted to int (Integer.parseInt).
     */
    public static List<ProductRow> readCsv(String text) {
        // TODO
        return List.of();
    }

    /**
     * 2. Groups the products by category in a Map<category, List<ProductRow>>.
     *    Keep the order in which the categories appear (LinkedHashMap, or Collectors.groupingBy
     *    with LinkedHashMap::new).
     */
    public static Map<String, List<ProductRow>> groupByCategory(List<ProductRow> products) {
        // TODO
        return Map.of();
    }

    /** 3. Returns the categories without repeats, in the order they appear. Use a LinkedHashSet. */
    public static List<String> uniqueCategories(List<ProductRow> products) {
        // TODO
        return List.of();
    }

    /**
     * 4. Finds the repeated ids (useful to check that an API does not return duplicates).
     *    Returns each repeated id only once, in ascending order.
     */
    public static List<Integer> duplicateIds(List<Integer> ids) {
        // TODO
        return List.of();
    }

    /**
     * 5. Compares what you expected against what the app returned and lists the price differences.
     *    Returns texts like "Thermal mug: expected 249, received 259".
     *    If an expected product is not in `received` (look it up by id), add "Travel backpack: not found".
     */
    public static List<String> priceDifferences(List<ProductRow> expected, List<ProductRow> received) {
        // TODO
        return List.of();
    }
}
