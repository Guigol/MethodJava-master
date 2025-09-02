package strings.Strings.demo;

public class AlternateCase {

    // Method that alternates uppercase and lowercase letters in a string
    // Useful for generating readable but visually distinct password variants
    public static String alternateCase(String text) {
        if (text == null || text.isEmpty()) {
            return text; // Return as is if null or empty
        }

        StringBuilder result = new StringBuilder();
        boolean upper = true; // Start with uppercase

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                if (upper) {
                    result.append(Character.toUpperCase(c));
                } else {
                    result.append(Character.toLowerCase(c));
                }
                upper = !upper; // Toggle case
            } else {
                // Non-letter characters remain unchanged
                result.append(c);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String input = "passwordExample123!";
        String output = alternateCase(input);
        System.out.println(output); // 👉 Output: "PaSsWoRdExAmPlE123!"
    }
}

