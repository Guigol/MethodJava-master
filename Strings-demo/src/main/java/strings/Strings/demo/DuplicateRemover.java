package strings.Strings.demo;

public class DuplicateRemover {

    // Method that removes consecutive duplicate characters from a string
    // Useful for cleaning user messages with repeated letters or punctuation
    public static String removeDuplicates(String text) {
        if (text == null || text.isEmpty()) {
            return text; // Return as is if null or empty
        }

        StringBuilder result = new StringBuilder();
        char previous = '\0'; // Initialize previous character to null

        for (char c : text.toCharArray()) {
            if (c != previous) {
                result.append(c);
                previous = c; // Update previous character
            }
            // If c == previous, skip the character
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String userMessage = "Bonjouuuur !!! J'ai besoiiiin d'aide....";
        String cleanedMessage = removeDuplicates(userMessage);
        System.out.println("Normalized message: " + cleanedMessage);
        // 👉 Output: "Bonjour ! J'ai besoin d'aide."
    }
}
