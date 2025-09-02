package strings.Strings.demo;

public class WordReverser {

    // Method that reverses the order of words in a given sentence
    // Useful for adapting sentence structure in machine translation
    public static String reverseWords(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return sentence; // Return as is if null or empty
        }

        // Split the sentence into words by spaces
        String[] words = sentence.split(" ");

        // Build the reversed sentence
        StringBuilder reversed = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i > 0) {
                reversed.append(" "); // Add space between words
            }
        }

        return reversed.toString();
    }

    public static void main(String[] args) {
        String frenchPhrase = "Je mange une pomme";
        String reversed = reverseWords(frenchPhrase);
        System.out.println(reversed); // 👉 Output: "pomme une mange Je"
    }
}

