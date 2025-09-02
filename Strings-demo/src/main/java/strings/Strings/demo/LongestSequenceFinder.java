package strings.Strings.demo;

public class LongestSequenceFinder {

    // Method that finds the longest sequence of identical consecutive characters
    // Useful for detecting potential errors in barcodes or repeated characters in text
    public static String longestSequence(String text) {
        if (text == null || text.isEmpty()) {
            return ""; // Return empty string if null or empty
        }

        char maxChar = text.charAt(0);
        int maxCount = 1;

        char currentChar = text.charAt(0);
        int currentCount = 1;

        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) == currentChar) {
                currentCount++;
            } else {
                currentChar = text.charAt(i);
                currentCount = 1;
            }

            if (currentCount > maxCount) {
                maxCount = currentCount;
                maxChar = currentChar;
            }
        }

        // Build the longest sequence string
        StringBuilder longest = new StringBuilder();
        for (int i = 0; i < maxCount; i++) {
            longest.append(maxChar);
        }

        return longest.toString();
    }

    public static void main(String[] args) {
        String input = "aaabbbbbcccc";
        System.out.println(longestSequence(input)); // 👉 Output: "bbbbb"

        String input2 = "abcde";
        System.out.println(longestSequence(input2)); // 👉 Output: "a"
    }
}
