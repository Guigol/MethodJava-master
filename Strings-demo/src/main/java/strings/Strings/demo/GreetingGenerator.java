package strings.Strings.demo;

public class GreetingGenerator {

    // Method that returns a greeting with the first letter capitalized
    public static String greet(String firstName) {
        if (firstName == null || firstName.isEmpty()) {
            return "Salut ! Saluuuut ! "; // fallback if no name is given
        }

        // Split in case of compound names (Lulu, Kiki, etc.)
        String[] parts = firstName.split("-");
        StringBuilder formattedName = new StringBuilder();

        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (!part.isEmpty()) {
                part = part.substring(0, 1).toUpperCase() + part.substring(1).toLowerCase();
            }
            formattedName.append(part);
            if (i < parts.length - 1) {
                formattedName.append("-");
            }
        }

        return "Salut ! Saluuuut ! " + formattedName.toString();
    }

    public static void main(String[] args) {
        String name = "lulu";
        System.out.println(greet(name)); // 👉 Salut ! Saluuuut ! Lulu
    }
}
