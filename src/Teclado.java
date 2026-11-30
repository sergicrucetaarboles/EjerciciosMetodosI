import java.util.Locale;
import java.util.Scanner;

public class Teclado {
    private static final Scanner SCANNER = new Scanner(System.in).useLocale(Locale.US);

    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (SCANNER.hasNextInt()) {
                int valor = SCANNER.nextInt();
                SCANNER.nextLine();
                return valor;
            }
            System.out.println("Error: introduce un número entero válido.");
            SCANNER.nextLine();
        }
    }

    public static int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= minimo && valor <= maximo) {
                return valor;
            }
            System.out.println("Error: el número debe estar entre " + minimo + " y " + maximo + ".");
        }
    }

    public static double leerDouble(String mensaje) {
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

    public static char leerCaracter(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = SCANNER.nextLine().trim();
            if (!linea.isEmpty()) {
                return Character.toLowerCase(linea.charAt(0));
            }
            System.out.println("Error: introduce un carácter.");
        }
    }
}
