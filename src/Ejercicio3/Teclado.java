package Ejercicio3;

import java.util.Locale;
import java.util.Scanner;

public class Teclado {
    private static final Scanner SCANNER =
            new Scanner(System.in).useLocale(Locale.US);

    public static double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (SCANNER.hasNextDouble()) {
                double valor = SCANNER.nextDouble();
                SCANNER.nextLine();
                return valor;
            }
            System.out.println("Error: introduce un número válido.");
            SCANNER.nextLine();
        }
    }

    public static int leerEnteroEnRango(
            String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            if (SCANNER.hasNextInt()) {
                int valor = SCANNER.nextInt();
                SCANNER.nextLine();
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
                System.out.println(
                        "Error: el número debe estar entre "
                                + minimo + " y " + maximo + ".");
            } else {
                System.out.println("Error: introduce un número entero válido.");
                SCANNER.nextLine();
            }
        }
    }
}

