package Object2.Object2.demo;

import java.util.*;
import java.util.function.Predicate;

public class FilterObjects {

    // Function to filter a map based on a condition applied to its values
    public static <K, V> Map<K, V> filterObject(Map<K, V> map, Predicate<V> condition) {
        Map<K, V> result = new HashMap<>();

        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (condition.test(entry.getValue())) {
                result.put(entry.getKey(), entry.getValue());
            }
        }

        return result;
    }

    public static void main(String[] args) {
        // Use case: Filtering out-of-stock products
        Map<String, Integer> inventory = Map.of(
                "laptop", 0,
                "smartphone", 5,
                "tablet", 0,
                "headphones", 8
        );

        System.out.println(filterObject(inventory, stock -> stock == 0));
        // {laptop=0, tablet=0}
    }
}
