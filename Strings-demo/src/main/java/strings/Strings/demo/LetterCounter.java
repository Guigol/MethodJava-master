package strings.Strings.demo;

public class LetterCounter {

    // Method that counts how many times a given character appears in a string
    public static int countOccurrences(String text, char letter) {
        if (text == null || text.isEmpty()) {
            return 0; // Return 0 if the string is null or empty
        }

        int count = 0;
        for (char c : text.toCharArray()) {
            if (c == letter) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String input = "Je mange une pomme";
        char target = 'a';
        System.out.println("Occurrences of '" + target + "': " + countOccurrences(input, target));
        // 👉 Output: Occurrences of 'e': 4
    }
}
