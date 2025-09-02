package ArrayObject_demo;

import java.util.*;
import java.lang.reflect.*;

// Helper class representing a Transaction
class Transaction {
    int id;
    String type;
    double amount;
    String category;

    public Transaction(int id, String type, double amount, String category) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("{id: %d, type: '%s', amount: %.2f, category: '%s'}", id, type, amount, category);
    }
}

// Main class
public class AggregateDataDemo {

    // Function to aggregate data by a property and sum numeric field
    public static <T> Map<Object, Double> aggregateData(T[] array, String groupByProperty, String sumProperty) {
        Map<Object, Double> result = new HashMap<>();
        for (T obj : array) {
            try {
                Field groupField = obj.getClass().getDeclaredField(groupByProperty);
                Field sumField = obj.getClass().getDeclaredField(sumProperty);
                groupField.setAccessible(true);
                sumField.setAccessible(true);

                Object key = groupField.get(obj);
                Double value = ((Number) sumField.get(obj)).doubleValue();

                result.put(key, result.getOrDefault(key, 0.0) + value);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Use case: Calculate totals by spending category
        Transaction[] transactions = {
                new Transaction(1, "debit", 100, "Food"),
                new Transaction(2, "debit", 50, "Food"),
                new Transaction(3, "credit", 75, "Income")
        };

        Map<Object, Double> aggregated = aggregateData(transactions, "category", "amount");
        System.out.println(aggregated);
        // Output: {Food=150.0, Income=75.0}
    }
}
