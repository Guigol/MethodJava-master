package strings.Strings.demo;

public class CharacterCounter {

// Méthode qui retourne la longueur sans espaces
public static int lengthNoSpaces(String text) {
    if (text == null) {
        return 0; // Gestion du cas null
    }
    // Supprime tous les espaces (y compris multiples ou tabulations)
    String noSpaces = text.replaceAll("\\s+", "");
    return noSpaces.length();
}

public static void main(String[] args) {
    String message = "Salut les martiens !";
    int length = lengthNoSpaces(message);
    System.out.println(length + " caractères");
}
}