package Object2.Object2.demo;

import java.util.*;

public class CreateObjectFromPairs {

    // Function to create a map from a list of key-value pairs
    public static <K, V> Map<K, V> createObjectFromPairs(List<Object[]> pairs) {
        Map<K, V> result = new HashMap<>();
        for (Object[] pair : pairs) {
            if (pair.length >= 2) {
                @SuppressWarnings("unchecked")
                K key = (K) pair[0];
                @SuppressWarnings("unchecked")
                V value = (V) pair[1];
                result.put(key, value);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Use case: Creating a product catalog
        List<Object[]> productPairs = Arrays.asList(
                new Object[]{"apples", 2.5},
                new Object[]{"bananas", 1.8},
                new Object[]{"oranges", 2.2}
        );

        System.out.println(createObjectFromPairs(productPairs));
        // Output: {apples=2.5, bananas=1.8, oranges=2.2}
    }
}

