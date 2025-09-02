package Object2.Object2.demo;

import java.util.*;

public class CountValuesInObject {

    // Function to count the occurrences of values in a map
    public static <K, V> Map<V, Integer> countValues(Map<K, V> inputMap) {
        Map<V, Integer> valueCounts = new HashMap<>();
        for (V value : inputMap.values()) {
            valueCounts.put(value, valueCounts.getOrDefault(value, 0) + 1);
        }
        return valueCounts;
    }

    public static void main(String[] args) {
        // Use case: Analyzing order statuses
        Map<String, String> orderStatuses = Map.of(
                "order1", "pending",
                "order2", "delivered",
                "order3", "pending",
                "order4", "cancelled",
                "order5", "pending"
        );

        System.out.println(countValues(orderStatuses));
        // Output: {pending=3, delivered=1, cancelled=1}
    }
}
