package Object2.Object2.demo;

import java.util.*;

public class MergeObjects {

    // Function to merge two maps by summing the values of common keys
    public static Map<String, Integer> mergeObjects(Map<String, Integer> map1, Map<String, Integer> map2) {
        Map<String, Integer> result = new HashMap<>(map1);

        for (Map.Entry<String, Integer> entry : map2.entrySet()) {
            result.merge(entry.getKey(), entry.getValue(), Integer::sum);
        }

        return result;
    }

    public static void main(String[] args) {
        // Use case: Merging monthly sales from two stores
        Map<String, Integer> store1Sales = Map.of(
                "january", 1000,
                "february", 1200,
                "march", 900
        );

        Map<String, Integer> store2Sales = Map.of(
                "january", 800,
                "february", 950,
                "march", 1100
        );

        System.out.println(mergeObjects(store1Sales, store2Sales));
        // {january=1800, february=2150, march=2000}
    }
}

