package Object2.Object2.demo;

import java.util.*;
import java.util.stream.*;

public class SortObjectByValue {

    // Function to sort a map by its values
    public static <K, V extends Comparable<? super V>> Map<K, V> sortObjectByValue(Map<K, V> inputMap) {
        return inputMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    public static void main(String[] args) {
        // Use case: Sorting player scores
        Map<String, Integer> playerScores = Map.of(
                "Alice", 85,
                "Bob", 92,
                "Charlie", 78,
                "David", 95
        );

        System.out.println(sortObjectByValue(playerScores));
        // Output: {Charlie=78, Alice=85, Bob=92, David=95}
    }
}
