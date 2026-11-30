package Ejercicio2;

import java.util.Locale;
import java.util.Scanner;

public class Teclado {
    private static final Scanner lector =
            new Scanner(System.in).useLocale(Locale.US);

    public static int leerEnteroEnRango(
            String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);

            if (lector.hasNextInt()) {
                int valor = lector.nextInt();
                lector.nextLine();

                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }

                System.out.println(
                        "Error: el número debe estar entre "
                                + minimo + " y " + maximo + ".");
            } else {
                System.out.println(
                        "Error: introduce un número entero válido.");
                lector.nextLine();
            }
        }
    }
}

