package Object2.Object2.demo;

import java.util.*;

public class GroupByProperty {

    // Function to group a list of maps by a specific property key
    public static Map<Object, List<Map<String, Object>>> groupByProperty(List<Map<String, Object>> items, String property) {
        Map<Object, List<Map<String, Object>>> grouped = new HashMap<>();

        for (Map<String, Object> item : items) {
            // Extract the value of the property used as a group key
            Object key = item.get(property);

            // If the key is not already in the map, initialize a new list
            grouped.computeIfAbsent(key, k -> new ArrayList<>());

            // Add the current item to the correct group
            grouped.get(key).add(item);
        }

        return grouped;
    }

    public static void main(String[] args) {
        // Example use case: Grouping students by their level
        List<Map<String, Object>> students = Arrays.asList(
                Map.of("name", "Alice", "level", "Beginner"),
                Map.of("name", "Bob", "level", "Intermediate"),
                Map.of("name", "Charlie", "level", "Beginner"),
                Map.of("name", "David", "level", "Advanced")
        );

        Map<Object, List<Map<String, Object>>> groupedStudents = groupByProperty(students, "level");

        // Print the result
        System.out.println(groupedStudents);
        /*
        Expected output:
        {
          Beginner=[{name=Alice, level=Beginner}, {name=Charlie, level=Beginner}],
          Intermediate=[{name=Bob, level=Intermediate}],
          Advanced=[{name=David, level=Advanced}]
        }
        */
    }
}
