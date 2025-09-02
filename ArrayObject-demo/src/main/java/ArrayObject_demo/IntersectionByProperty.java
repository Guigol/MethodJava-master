package ArrayObject_demo;

import java.util.*;
import java.lang.reflect.*;

// Helper class representing a Book
class Book {
    int id;
    String title;
    String author;
    boolean available;

    public Book(int id, String title, String author, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("{id: %d, title: '%s', author: '%s', available: %b}", id, title, author, available);
    }
}

// Main class
public class IntersectionByProperty {

    // Function to find intersection between two arrays of objects based on a property
    public static <T> List<T> findIntersection(T[] array1, T[] array2, String propertyName) {
        List<T> result = new ArrayList<>();
        try {
            // Build a set of property values from array2
            Set<Object> valuesSet = new HashSet<>();
            for (T obj2 : array2) {
                Field field = obj2.getClass().getDeclaredField(propertyName);
                field.setAccessible(true);
                valuesSet.add(field.get(obj2));
            }

            // Keep objects from array1 whose property value is in array2
            for (T obj1 : array1) {
                Field field = obj1.getClass().getDeclaredField(propertyName);
                field.setAccessible(true);
                Object value = field.get(obj1);
                if (valuesSet.contains(value)) {
                    result.add(obj1);
                }
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
        return result;
    }

    public static void main(String[] args) {
        // Use case: Finding books available in both libraries by title
        Book[] library1 = {
                new Book(1, "1984", "Orwell", true),
                new Book(2, "Dune", "Herbert", false)
        };
        Book[] library2 = {
                new Book(3, "1984", "Orwell", true),
                new Book(4, "Foundation", "Asimov", true)
        };

        List<Book> intersection = findIntersection(library1, library2, "title");
        System.out.println(intersection);
        // Output: [{id: 1, title: '1984', author: 'Orwell', available: true}]
    }
}

