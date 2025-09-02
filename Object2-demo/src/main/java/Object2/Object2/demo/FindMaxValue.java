package Object2.Object2.demo;

import java.util.*;

public class FindMaxValue {

    // Function to find the maximum value in a map
    public static <K, V extends Comparable<V>> V findMaxValue(Map<K, V> map) {
        return Collections.max(map.values());
    }

    public static void main(String[] args) {
        // Use case: Finding the highest score in a game
        Map<String, Integer> gameScores = Map.of(
                "level1", 850,
                "level2", 920,
                "level3", 880,
                "level4", 1020
        );

        System.out.println(findMaxValue(gameScores)); // Output: 1020
    }
}
