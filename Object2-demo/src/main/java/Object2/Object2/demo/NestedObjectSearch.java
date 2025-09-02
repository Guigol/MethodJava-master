package Object2.Object2.demo;

import java.util.*;

public class NestedObjectSearch {

    // Recursive method to search for a value in a nested map
    // Returns the path (list of keys) if the value is found, or an empty list if not found
    public static List<String> findValueInObject(Map<String, Object> map, Object target) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();

            // Check if the value matches the target
            if (Objects.equals(value, target)) {
                return new ArrayList<>(List.of(key));
            }

            // If the value is another map, search inside recursively
            if (value instanceof Map) {
                List<String> subPath = findValueInObject((Map<String, Object>) value, target);
                if (!subPath.isEmpty()) {
                    // Prepend the current key to the path
                    subPath.add(0, key);
                    return subPath;
                }
            }
        }
        return Collections.emptyList(); // No match found
    }

    public static void main(String[] args) {
        // Example nested configuration structure
        Map<String, Object> config = Map.of(
                "app", Map.of(
                        "name", "MonApp",
                        "settings", Map.of(
                                "theme", "dark",
                                "notifications", Map.of(
                                        "email", true,
                                        "push", false
                                )
                        )
                )
        );

        System.out.println(findValueInObject(config, "dark"));
        // 👉 Output: [app, settings, theme]
    }
}
