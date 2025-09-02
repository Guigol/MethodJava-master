package ArrayObject_demo;

import java.util.*;
import java.lang.reflect.*;

// Helper class representing a Product
class Product {
    int id;
    String name;
    String category;
    double price;

    public Product(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("{id: %d, name: '%s', category: '%s', price: %.2f}", id, name, category, price);
    }
}

// Main class
public class GroupByProperty {

    // Function to group objects by a given property
    public static <T> Map<Object, List<T>> groupBy(T[] objects, String propertyName) {
        Map<Object, List<T>> result = new HashMap<>();
        for (T obj : objects) {
            try {
                Field field = obj.getClass().getDeclaredField(propertyName);
                field.setAccessible(true);
                Object key = field.get(obj);
                result.computeIfAbsent(key, k -> new ArrayList<>()).add(obj);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Use case: Grouping products by category in an e-commerce
        Product[] products = {
                new Product(1, "Laptop", "Electronics", 999),
                new Product(2, "Smartphone", "Electronics", 699),
                new Product(3, "T-shirt", "Clothing", 29)
        };

        Map<Object, List<Product>> grouped = groupBy(products, "category");
        System.out.println(grouped);
        // Output: {Electronics=[{id: 1, name: 'Laptop', category: 'Electronics', price: 999.00}, {id: 2, name: 'Smartphone', category: 'Electronics', price: 699.00}], Clothing=[{id: 3, name: 'T-shirt', category: 'Clothing', price: 29.00}]}
    }
}

