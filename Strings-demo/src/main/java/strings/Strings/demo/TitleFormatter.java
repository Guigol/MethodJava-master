package strings.Strings.demo;

public class TitleFormatter {

    // Method that capitalizes the first letter of each word
    // Useful for standardizing document titles or headings
    public static String capitalizeWords(String text) {
        if (text == null || text.isEmpty()) {
            return text; // Return as is if null or empty
        }

        String[] words = text.split("\\s+"); // Split by spaces
        StringBuilder capitalized = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                // Capitalize first letter and keep the rest lowercase
                word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
                capitalized.append(word);
                if (i < words.length - 1) {
                    capitalized.append(" "); // Add space between words
                }
            }
        }

        return capitalized.toString();
    }

    public static void main(String[] args) {
        String title = "bienvenue sur notre site web";
        System.out.println(capitalizeWords(title)); // 👉 Output: "Bienvenue Sur Notre Site Web"
    }
}

