package Object2.Object2.demo;

import java.util.*;

public class ObjectValues {

    // Function to retrieve all values from a map
    public static <K, V> Collection<V> getValues(Map<K, V> map) {
        return map.values();
    }

    public static void main(String[] args) {
        // Use case: Retrieving a player's scores
        Map<String, Integer> scores = Map.of(
                "level1", 100,
                "level2", 85,
                "level3", 95
        );

        System.out.println(getValues(scores)); // [100, 85, 95]
    }
}
