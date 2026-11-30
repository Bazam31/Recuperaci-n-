import bibliotecas.Matematicas;
import bibliotecas.Texto;
import bibliotecas.Estadistica;
import bibliotecas.Fechas;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
            System.out.println();
            System.out.println("===== MENÚ PRINCIPAL =====");
            System.out.println("1. Matematicas");
            System.out.println("2. Texto");
            System.out.println("3. Estadistica");
            System.out.println("4. Fechas");
            System.out.println("5. Salir");
            opcion = leerEntero(teclado, "Elige una opción (1-5): ", 1, 5);

            switch (opcion) {
                case 1:
                    probarMatematicas(teclado);
                    break;
                case 2:
                    probarTexto(teclado);
                    break;
                case 3:
                    probarEstadistica(teclado);
                    break;
                case 4:
                    probarFechas(teclado);
                    break;
                case 5:
                    System.out.println("Fin del programa. ¡Hasta luego!");
                    break;
            }
        }
        teclado.close();
    }

    // ---------- Opción 1: Matematicas ----------
    public static void probarMatematicas(Scanner teclado) {
        System.out.println("\n--- Matematicas ---");

        double numero = leerDecimal(teclado, "Escribe un número (puede ser negativo): ");
        System.out.println("Valor absoluto de " + numero + " = " + Matematicas.valorAbsoluto(numero));

        int entero = leerEntero(teclado, "Escribe un entero entre 0 y 100000 para ver si es primo: ", 0, 100000);
        if (Matematicas.esPrimo(entero)) {
            System.out.println(entero + " SÍ es primo.");
        } else {
            System.out.println(entero + " NO es primo.");
        }
    }

    // ---------- Opción 2: Texto ----------
    public static void probarTexto(Scanner teclado) {
        System.out.println("\n--- Texto ---");

        String frase = leerTexto(teclado, "Escribe una palabra o frase: ");
        System.out.println("Vocales que tiene: " + Texto.contarVocales(frase));
        System.out.println("Con la primera letra en mayúscula: " + Texto.primeraMayuscula(frase));
    }

    // ---------- Opción 3: Estadistica ----------
    public static void probarEstadistica(Scanner teclado) {
        System.out.println("\n--- Estadistica ---");

        int cantidad = leerEntero(teclado, "¿Cuántas notas quieres generar? (1 a 50): ", 1, 50);
        int[] notas = Estadistica.generarNotas(cantidad);

        System.out.println("Notas generadas: " + Arrays.toString(notas));
        System.out.println("Reprobados (nota menor a 14): " + Estadistica.reprobados(notas));
        System.out.println("Mediana: " + Estadistica.mediana(notas));
    }

    // ---------- Opción 4: Fechas ----------
    public static void probarFechas(Scanner teclado) {
        System.out.println("\n--- Fechas ---");

        int anio = leerEntero(teclado, "Escribe un año (1 a 9999) para ver si es bisiesto: ", 1, 9999);
        if (Fechas.esBisiesto(anio)) {
            System.out.println(anio + " SÍ es bisiesto.");
        } else {
            System.out.println(anio + " NO es bisiesto.");
        }

        System.out.println("Ahora escribe una fecha para ver cuántos días faltan desde hoy:");
        LocalDate fecha = leerFecha(teclado);
        long dias = Fechas.diasHasta(fecha);
        if (dias >= 0) {
            System.out.println("Faltan " + dias + " días para el " + Fechas.formatear(fecha));
        } else {
            System.out.println("El " + Fechas.formatear(fecha) + " ya pasó hace " + (-dias) + " días");
        }
    }

    // ---------- Métodos para leer y validar datos ----------

    // Pide un entero y repite hasta que sea válido y esté entre min y max.
    public static int leerEntero(Scanner teclado, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String linea = teclado.nextLine().trim();
            try {
                int valor = Integer.parseInt(linea);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Error: el número debe estar entre " + min + " y " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Error: escribe un número entero válido.");
            }
        }
    }

    // Pide un número decimal y repite hasta que sea válido.
    public static double leerDecimal(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = teclado.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Error: escribe un número válido.");
            }
        }
    }

    // Pide un texto y repite hasta que no esté vacío.
    public static String leerTexto(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = teclado.nextLine();
            if (!linea.trim().isEmpty()) {
                return linea;
            }
            System.out.println("Error: no puedes dejar el texto vacío.");
        }
    }

    // Pide año, mes y día validando que la fecha exista (no existe el mes 13 ni el 31 de abril).
    public static LocalDate leerFecha(Scanner teclado) {
        int anio = leerEntero(teclado, "  Año (1 a 9999): ", 1, 9999);
        int mes = leerEntero(teclado, "  Mes (1 a 12): ", 1, 12);
        int diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
        int dia = leerEntero(teclado, "  Día (1 a " + diasDelMes + "): ", 1, diasDelMes);
        return LocalDate.of(anio, mes, dia);
    }
}
