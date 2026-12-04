package academy.level2.m2_7_collections_and_data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Exercise {

    public static List<ProductRow> readCsv(String text) {
        List<String> lines = text.lines().map(String::trim).filter(l -> !l.isEmpty()).toList();
        List<String> columns = Arrays.stream(lines.get(0).split(",")).map(String::trim).toList();
        List<ProductRow> rows = new ArrayList<>();
        for (String line : lines.subList(1, lines.size())) {
            String[] values = line.split(",");
            Map<String, String> row = new LinkedHashMap<>();
            for (int i = 0; i < columns.size(); i++) row.put(columns.get(i), values[i].trim());
            rows.add(new ProductRow(Integer.parseInt(row.get("id")), row.get("name"),
                    Integer.parseInt(row.get("price")), row.get("category")));
        }
        return rows;
    }

    public static Map<String, List<ProductRow>> groupByCategory(List<ProductRow> products) {
        return products.stream().collect(Collectors.groupingBy(ProductRow::category, LinkedHashMap::new, Collectors.toList()));
    }

    public static List<String> uniqueCategories(List<ProductRow> products) {
        Set<String> categories = new LinkedHashSet<>();
        for (ProductRow p : products) categories.add(p.category());
        return List.copyOf(categories);
    }

    public static List<Integer> duplicateIds(List<Integer> ids) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> repeated = new TreeSet<>(); // TreeSet keeps them sorted
        for (int id : ids) {
            if (!seen.add(id)) repeated.add(id);
        }
        return List.copyOf(repeated);
    }

    public static List<String> priceDifferences(List<ProductRow> expected, List<ProductRow> received) {
        Map<Integer, ProductRow> byId = received.stream().collect(Collectors.toMap(ProductRow::id, Function.identity()));
        List<String> differences = new ArrayList<>();
        for (ProductRow e : expected) {
            ProductRow r = byId.get(e.id());
            if (r == null) differences.add(e.name() + ": not found");
            else if (r.price() != e.price()) differences.add(e.name() + ": expected " + e.price() + ", received " + r.price());
        }
        return differences;
    }
}
