package strings.Strings.demo;

public class ExclamationChecker {

    // Method that checks if a string ends with "!"
    public static boolean endsWithExclamation(String text) {
        if (text == null || text.isEmpty()) {
            return false; // Safety check: return false if string is null or empty
        }
        return text.endsWith("!");
    }

    public static void main(String[] args) {
        String input = "Je suis épuisée !";
        System.out.println(endsWithExclamation(input)); // 👉 true

        String input2 = "Je suis en pleine forme";
        System.out.println(endsWithExclamation(input2)); // 👉 false
    }
}
