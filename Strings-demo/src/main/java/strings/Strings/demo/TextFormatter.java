package strings.Strings.demo;

public class TextFormatter {

    // Method that truncates text and adds ellipsis if it exceeds maxLength
    // Useful for formatting product descriptions for social media or different platforms
    public static String truncate(String text, int maxLength) {
        if (text == null || text.isEmpty()) {
            return text; // Return as is if null or empty
        }

        if (maxLength <= 0) {
            return "..."; // If maxLength is non-positive, return just ellipsis
        }

        if (text.length() <= maxLength) {
            return text; // No truncation needed
        }

        // Truncate the text and add ellipsis
        return text.substring(0, maxLength).trim() + "...";
    }

    public static void main(String[] args) {
        String description = "Ceci est une très longue description d'un produit";
        System.out.println(truncate(description, 20)); // 👉 Output: "Ceci est une très..."

        String shortDesc = "Petit texte";
        System.out.println(truncate(shortDesc, 20)); // 👉 Output: "Petit texte"
    }
}
