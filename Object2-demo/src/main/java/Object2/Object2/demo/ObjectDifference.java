package Object2.Object2.demo;

import java.util.*;

public class ObjectDifference {

    // Function to compare differences between two maps
    public static Map<String, Map<String, Object>> compareDifferences(Map<String, Object> oldObj, Map<String, Object> newObj) {
        Map<String, Map<String, Object>> differences = new HashMap<>();

        // Check for modified and removed fields
        for (String key : oldObj.keySet()) {
            if (!newObj.containsKey(key)) {
                // Field was removed
                differences.put(key, Map.of(
                        "type", "removed",
                        "old", oldObj.get(key)
                ));
            } else if (!Objects.equals(oldObj.get(key), newObj.get(key))) {
                // Field was modified
                differences.put(key, Map.of(
                        "type", "modified",
                        "old", oldObj.get(key),
                        "new", newObj.get(key)
                ));
            }
        }

        // Check for added fields
        for (String key : newObj.keySet()) {
            if (!oldObj.containsKey(key)) {
                differences.put(key, Map.of(
                        "type", "added",
                        "new", newObj.get(key)
                ));
            }
        }

        return differences;
    }

    public static void main(String[] args) {
        // Use case: Tracking user profile changes
        Map<String, Object> oldProfile = Map.of(
                "name", "Jean Dupont",
                "email", "jean@email.com",
                "age", 30
        );

        Map<String, Object> newProfile = Map.of(
                "name", "Jean Dupont",
                "email", "jean.dupont@email.com",
                "age", 31,
                "phone", "0123456789"
        );

        System.out.println(compareDifferences(oldProfile, newProfile));
        /*
        Expected output:
        {
            email={type=modified, old=jean@email.com, new=jean.dupont@email.com},
            age={type=modified, old=30, new=31},
            phone={type=added, new=0123456789}
        }
        */
    }
}


