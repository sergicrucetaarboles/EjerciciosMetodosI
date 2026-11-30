import java.util.Locale;
import java.util.Scanner;


public class Ejercicio5 {

    final double CERO_ABSOLUTO_CELSIUS = -273.15;
    final double CERO_ABSOLUTO_FAHRENHEIT = -459.67;

    Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        Main programa = new Main();
        programa.inicio();
    }
    public void inicio() {
        teclado.useLocale(Locale.US); // Permite escribir decimales con punto

        int opcion = pedirOpcion();

        if (opcion == 1) {

        }  else {

        }
    }
}