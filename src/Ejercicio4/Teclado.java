package Ejercicio4;

import java.util.Locale;
import java.util.Scanner;

public class Teclado {
    private static final Scanner SCANNER =
            new Scanner(System.in).useLocale(Locale.US);

    public static double leerDecimalPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (SCANNER.hasNextDouble()) {
                double valor = SCANNER.nextDouble();
                SCANNER.nextLine();
                if (valor >= 0) {
                    return valor;
                }
                System.out.println("Error: el importe no puede ser negativo.");
            } else {
                System.out.println("Error: introduce un número válido.");
                SCANNER.nextLine();
            }
        }
    }
}

