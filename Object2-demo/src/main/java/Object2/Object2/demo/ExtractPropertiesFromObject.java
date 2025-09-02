package Object2.Object2.demo;

import java.util.*;

public class ExtractPropertiesFromObject {

    // Function to extract specific properties from a map
    public static Map<String, Object> extractProperties(Map<String, Object> inputMap, String[] keys) {
        Map<String, Object> extracted = new HashMap<>();
        for (String key : keys) {
            if (inputMap.containsKey(key)) {
                extracted.put(key, inputMap.get(key));
            }
        }
        return extracted;
    }

    public static void main(String[] args) {
        // Use case: Extracting public information from a user profile
        Map<String, Object> userProfile = Map.of(
                "name", "Jean Martin",
                "email", "jean@email.com",
                "password", "secret123",
                "age", 35,
                "address", "123 Main Street"
        );

        String[] publicInfo = {"name", "age"};
        System.out.println(extractProperties(userProfile, publicInfo));
        // Output: {name=Jean Martin, age=35}
    }
}
