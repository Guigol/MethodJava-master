package Object2.Object2.demo;

import java.util.*;

public class FindValueInNestedMap {

    // Function to find the path of a value in a nested map
    public static List<String> findValueInObject(Map<String, Object> map, Object target) {
        List<String> path = new ArrayList<>();
        if (search(map, target, path)) {
            return path;
        }
        return Collections.emptyList();
    }

    private static boolean search(Map<String, Object> map, Object target, List<String> path) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            path.add(entry.getKey());
            if (entry.getValue() instanceof Map) {
                @SuppressWarnings("unchecked")
                Map<String, Object> nestedMap = (Map<String, Object>) entry.getValue();
                if (search(nestedMap, target, path)) {
                    return true;
                }
            } else if (Objects.equals(entry.getValue(), target)) {
                return true;
            }
            path.remove(path.size() - 1);
        }
        return false;
    }

    public static void main(String[] args) {
        // Use case: Searching in a configuration structure
        Map<String, Object> config = Map.of(
                "app", Map.of(
                        "name", "MyApp",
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
        // Output: [app, settings, theme]
    }
}
