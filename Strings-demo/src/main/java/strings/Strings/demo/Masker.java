package strings.Strings.demo;

public class Masker {

    // Method that masks all characters in a string except the last N characters
    // Useful for secure display of sensitive data
    public static String maskString(String text, int visibleCount) {
        if (text == null || text.isEmpty()) {
            return text; // Return as is if null or empty
        }

        int length = text.length();
        if (visibleCount >= length) {
            return text; // If visibleCount >= string length, return the whole string
        }

        // Build a masked string with '*' for hidden characters
        StringBuilder masked = new StringBuilder();
        for (int i = 0; i < length - visibleCount; i++) {
            masked.append('*');
        }

        // Append the last N characters unmasked
        masked.append(text.substring(length - visibleCount));

        return masked.toString();
    }

    public static void main(String[] args) {
        String cardNumber = "1234567890122588";
        System.out.println(maskString(cardNumber, 4)); // 👉 Output: "************3456"

        String shortCard = "1234";
        System.out.println(maskString(shortCard, 6)); // 👉 Output: "1234" (visibleCount >= length)
    }
}
