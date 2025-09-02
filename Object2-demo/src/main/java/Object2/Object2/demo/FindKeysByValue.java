package Object2.Object2.demo;

import java.util.*;

public class FindKeysByValue {

    // Function to find keys in a map that match a specific value
    public static <K, V> List<K> findKeysByValue(Map<K, V> map, V value) {
        List<K> keys = new ArrayList<>();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (Objects.equals(entry.getValue(), value)) {
                keys.add(entry.getKey());
            }
        }
        return keys;
    }

    public static void main(String[] args) {
        // Use case: Searching for out-of-stock products
        Map<String, Integer> productStock = Map.of(
                "laptop", 0,
                "mouse", 5,
                "keyboard", 0,
                "monitor", 3
        );

        System.out.println(findKeysByValue(productStock, 0));
        // Output: [laptop, keyboard]
    }
}
