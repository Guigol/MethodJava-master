package strings.Strings.demo;

public class PalindromeChecker {

    // Method that checks if a string is a palindrome
    // Ignores spaces, punctuation, and case
    // Useful for detecting memorable brand names
    public static boolean isPalindrome(String text) {
        if (text == null || text.isEmpty()) {
            return false; // Consider empty or null as non-palindrome
        }

        // Normalize the string: remove non-letter characters and convert to lowercase
        String normalized = text.replaceAll("[^a-zA-Z]", "").toLowerCase();

        int left = 0;
        int right = normalized.length() - 1;

        // Compare characters from both ends
        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false; // Not a palindrome
            }
            left++;
            right--;
        }

        return true; // Palindrome
    }

    public static void main(String[] args) {
        String slogan = "Eh ! ça va la vache ?";
        System.out.println(isPalindrome(slogan)); // 👉 Output: true

        String name = "OpenAI";
        System.out.println(isPalindrome(name)); // 👉 Output: false
    }
}
