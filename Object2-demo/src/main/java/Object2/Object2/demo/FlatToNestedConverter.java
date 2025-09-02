package Object2.Object2.demo;

import java.util.*;

public class FlatToNestedConverter {

    // Function to convert a flat map into a nested map using dots as separators
    public static Map<String, Object> flatToNested(Map<String, Object> flatMap) {
        Map<String, Object> nestedMap = new HashMap<>();

        for (Map.Entry<String, Object> entry : flatMap.entrySet()) {
            String[] keys = entry.getKey().split("\\.");
            Map<String, Object> current = nestedMap;

            for (int i = 0; i < keys.length - 1; i++) {
                current = (Map<String, Object>) current.computeIfAbsent(keys[i], k -> new HashMap<>());
            }

            current.put(keys[keys.length - 1], entry.getValue());
        }

        return nestedMap;
    }

    public static void main(String[] args) {
        // Use case: Application configuration
        Map<String, Object> flatConfig = Map.of(
                "app.name", "MyApp",
                "app.version", "1.0.0",
                "database.host", "localhost",
                "database.port", 5432
        );

        System.out.println(flatToNested(flatConfig));
        // {app={name=MyApp, version=1.0.0}, database={host=localhost, port=5432}}
    }
}

