package bibliotecas;

public class Texto {

    public static String mayusculas(String texto) {
        return texto.toUpperCase();
    }

    public static String minusculas(String texto) {
        return texto.toLowerCase();
    }

    public static int contarCaracteres(String texto) {
        return texto.length();
    }

    public static String invertir(String texto) {
        return new StringBuilder(texto).reverse().toString();
    }

    // ---------------- MÉTODOS NUEVOS ----------------

    // Cuenta cuántas vocales (a, e, i, o, u) tiene un texto.
    // Usa toLowerCase, length y charAt de String. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    public static int contarVocales(String t) {
        String minus = t.toLowerCase();
        int contador = 0;
        for (int i = 0; i < minus.length(); i++) {
            char c = minus.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                contador++;
            }
        }
        return contador;
    }

    // Pone en mayúscula solo la primera letra y deja el resto en minúscula.
    // Usa trim, substring, toUpperCase y toLowerCase de String. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    public static String primeraMayuscula(String t) {
        String limpio = t.trim();
        if (limpio.length() == 0) {
            return limpio;
        }
        String primera = limpio.substring(0, 1).toUpperCase();
        String resto = limpio.substring(1).toLowerCase();
        return primera + resto;
    }
}
