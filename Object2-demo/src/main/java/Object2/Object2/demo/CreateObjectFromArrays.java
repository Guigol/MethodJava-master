package Object2.Object2.demo;

import java.util.*;

public class CreateObjectFromArrays {

    // Function to create a map from two arrays: one of keys and one of values
    public static <K, V> Map<K, V> createObjectFromArrays(K[] keys, V[] values) {
        Map<K, V> result = new HashMap<>();
        int length = Math.min(keys.length, values.length);
        for (int i = 0; i < length; i++) {
            result.put(keys[i], values[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        // Use case: Creating a score map from player names and their points
        String[] playerNames = {"Alice", "Bob", "Charlie"};
        Integer[] scores = {100, 85, 90};

        System.out.println(createObjectFromArrays(playerNames, scores));
        // Output: {Alice=100, Bob=85, Charlie=90}
    }
}

