package ArrayObject_demo;

import java.util.*;
import java.lang.reflect.*;

// Helper class representing a User
class User {
    int id;
    String name;
    int age;
    boolean active;

    public User(int id, String name, int age, boolean active) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.active = active;
    }

    @Override
    public String toString() {
        return String.format("{id: %d, name: '%s', age: %d, active: %b}", id, name, age, active);
    }
}

// Main class (must match the filename: FilterByProperty.java)
public class FilterByProperty {

    // Function to filter objects by a given property and its value
    public static <T> List<T> filterByProperty(T[] objects, String propertyName, Object value) {
        List<T> result = new ArrayList<>();
        for (T obj : objects) {
            try {
                Field field = obj.getClass().getDeclaredField(propertyName);
                field.setAccessible(true);
                Object fieldValue = field.get(obj);
                if (Objects.equals(fieldValue, value)) {
                    result.add(obj);
                }
            } catch (NoSuchFieldException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Use case: Filtering active users in an application
        User[] users = {
                new User(1, "Alice", 25, true),
                new User(2, "Bob", 30, false),
                new User(3, "Charlie", 35, true)
        };

        List<User> activeUsers = filterByProperty(users, "active", true);
        System.out.println(activeUsers);
        // Output: [{id: 1, name: 'Alice', age: 25, active: true}, {id: 3, name: 'Charlie', age: 35, active: true}]
    }
}
