package strings.Strings.demo;

public class CamelCaseConverter {

    // Method that converts a string with underscores to camelCase
    // Useful for migrating database column names to JavaScript properties
    public static String toCamelCase(String text) {
        if (text == null || text.isEmpty()) {
            return text; // Return as is if null or empty
        }

        StringBuilder camelCase = new StringBuilder();
        String[] parts = text.split("_"); // Split by underscore

        // Loop through all parts
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i].toLowerCase(); // Convert to lowercase
            if (i > 0) {
                // Capitalize the first letter of each part except the first
                part = part.substring(0, 1).toUpperCase() + part.substring(1);
            }
            camelCase.append(part);
        }

        return camelCase.toString();
    }

    public static void main(String[] args) {
        String sqlColumnName = "user_first_name";
        String javascriptProperty = toCamelCase(sqlColumnName);
        System.out.println(javascriptProperty); // 👉 Output: "userFirstName"
    }
}
