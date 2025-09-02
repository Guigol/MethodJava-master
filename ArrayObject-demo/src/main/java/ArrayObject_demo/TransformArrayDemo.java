package ArrayObject_demo;

import java.util.*;
import java.util.function.Function;

// Helper class representing an Employee
class Employee {
    private int id;
    private String firstName;
    private String lastName;
    private double salary;

    public Employee(int id, String firstName, String lastName, double salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("{id: %d, firstName: '%s', lastName: '%s', salary: %.2f}", id, firstName, lastName, salary);
    }
}

// Main class
public class TransformArrayDemo {

    // Function to transform an array of objects using a custom mapper
    public static <T, R> List<R> transformArray(T[] array, Function<T, R> mapper) {
        List<R> result = new ArrayList<>();
        for (T item : array) {
            result.add(mapper.apply(item));
        }
        return result;
    }

    public static void main(String[] args) {
        // Use case: Creating a salary report with full names
        Employee[] employees = {
                new Employee(1, "John", "Doe", 50000),
                new Employee(2, "Jane", "Smith", 60000)
        };

        Function<Employee, Map<String, Object>> transformer = emp -> {
            Map<String, Object> result = new HashMap<>();
            result.put("id", emp.getId());
            result.put("fullName", emp.getFirstName() + " " + emp.getLastName());
            result.put("annualSalary", emp.getSalary() * 12);
            return result;
        };

        List<Map<String, Object>> transformed = transformArray(employees, transformer);
        System.out.println(transformed);
        // Output: [{id=1, fullName=John Doe, annualSalary=600000.0}, {id=2, fullName=Jane Smith, annualSalary=720000.0}]
    }
}

