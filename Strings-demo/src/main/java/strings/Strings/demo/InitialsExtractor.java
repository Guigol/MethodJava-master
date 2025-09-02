package strings.Strings.demo;

public class InitialsExtractor {

    // Method that extracts initials from a full name
    // Useful for generating unique employee identifiers
    public static String getInitials(String fullName) {
        if (fullName == null || fullName.isEmpty()) {
            return ""; // Return empty string if null or empty
        }

        StringBuilder initials = new StringBuilder();
        // Split the name by spaces
        String[] parts = fullName.trim().split("\\s+");

        for (String part : parts) {
            if (!part.isEmpty()) {
                // Append the first character of each part in uppercase
                initials.append(Character.toUpperCase(part.charAt(0)));
            }
        }

        return initials.toString();
    }

    public static void main(String[] args) {
        String employeeName = "Jean Pierre Dupont";
        String employeeInitials = getInitials(employeeName);
        System.out.println("Employee initials: " + employeeInitials);
        // 👉 Output: "JPD"
    }
}
