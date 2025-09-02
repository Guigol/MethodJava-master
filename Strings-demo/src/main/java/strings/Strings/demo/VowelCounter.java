package strings.Strings.demo;

public class VowelCounter {

    // Method that counts the number of vowels (a, e, i, o, u) in a string
    // Useful for analyzing phonetic patterns in poetry
    public static int countVowels(String text) {
        if (text == null || text.isEmpty()) {
            return 0; // Return 0 if the string is null or empty
        }

        int count = 0;
        // Convert string to lowercase to simplify comparison
        text = text.toLowerCase();

        // Loop through each character
        for (char c : text.toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        String line = "Je mange une pomme";
        int vowels = countVowels(line);
        System.out.println("Number of vowels: " + vowels); // 👉 Output: 6
    }
}

