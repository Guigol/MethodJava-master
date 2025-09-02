package Object2.Object2.demo;

import java.util.*;

public class ObjectValidation {

    // Function to validate an object against a schema
    public static boolean validateObject(Map<String, Object> object, Map<String, String> schema) {
        for (Map.Entry<String, String> entry : schema.entrySet()) {
            String key = entry.getKey();
            String expectedType = entry.getValue();

            // If the object does not contain the required key, return false
            if (!object.containsKey(key)) {
                return false;
            }

            Object value = object.get(key);

            // Check the type of the value against the expected type
            switch (expectedType) {
                case "string":
                    if (!(value instanceof String)) return false;
                    break;
                case "number":
                    if (!(value instanceof Number)) return false;
                    break;
                case "boolean":
                    if (!(value instanceof Boolean)) return false;
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported type: " + expectedType);
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // Example use case: User form validation
        Map<String, String> userSchema = Map.of(
                "name", "string",
                "age", "number",
                "email", "string"
        );

        Map<String, Object> userInput = Map.of(
                "name", "Marie",
                "age", 25,
                "email", "marie@email.com"
        );

        System.out.println(validateObject(userInput, userSchema)); // true
    }
}

