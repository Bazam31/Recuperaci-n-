package bibliotecas;

public class Matematicas {

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    public static double raiz(double numero) {
        return Math.sqrt(numero);
    }

    // ---------------- MÉTODOS NUEVOS ----------------

    // Devuelve el valor absoluto de un número (sin el signo negativo).
    // Usa Math.abs. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
    public static double valorAbsoluto(double n) {
        return Math.abs(n);
    }

    // Dice si un número es primo (solo se divide para 1 y para sí mismo).
    // Se resuelve con lógica: un for y el operador % (residuo). No usa método estándar.
    public static boolean esPrimo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
