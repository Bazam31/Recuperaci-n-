package bibliotecas;

import java.util.Arrays;
import java.util.Random;

public class Estadistica {

    // Generar notas aleatorias entre 0 y 20
    public static int[] generarNotas(int cantidad) {
        Random azar = new Random();
        int[] notas = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            notas[i] = azar.nextInt(21); // 0 a 20
        }
        return notas;
    }

    // Calcular el promedio
    public static double promedio(int[] notas) {
        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }
        return (double) suma / notas.length;
    }

    // Nota más alta
    public static int maximo(int[] notas) {
        int[] ordenadas = ordenar(notas);
        return ordenadas[ordenadas.length - 1];
    }

    // Nota más baja
    public static int minimo(int[] notas) {
        int[] ordenadas = ordenar(notas);
        return ordenadas[0];
    }

    // Contar aprobados (nota >= 14)
    public static int aprobados(int[] notas) {
        int contador = 0;
        for (int nota : notas) {
            if (nota >= 14) {
                contador++;
            }
        }
        return contador;
    }

    // Devolver una copia ordenada de menor a mayor
    public static int[] ordenar(int[] notas) {
        int[] copia = Arrays.copyOf(notas, notas.length);
        Arrays.sort(copia);
        return copia;
    }

    // ---------------- MÉTODOS NUEVOS ----------------

    // Cuenta cuántas notas son menores que 14 (los reprobados).
    // Se resuelve con lógica: un for y un if. No usa método estándar.
    public static int reprobados(int[] notas) {
        int contador = 0;
        for (int nota : notas) {
            if (nota < 14) {
                contador++;
            }
        }
        return contador;
    }

    // Devuelve la mediana: la nota que queda en el centro cuando están ordenadas.
    // Si hay cantidad par de notas, es el promedio de las dos del centro.
    // Usa Arrays.sort (dentro de ordenar). Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html
    public static double mediana(int[] notas) {
        int[] ordenadas = ordenar(notas);
        int mitad = ordenadas.length / 2;
        if (ordenadas.length % 2 == 0) {
            return (ordenadas[mitad - 1] + ordenadas[mitad]) / 2.0;
        }
        return ordenadas[mitad];
    }
}
