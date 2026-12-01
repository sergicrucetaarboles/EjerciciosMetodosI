package Ejercicio5;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Ejercicio5 programa = new Ejercicio5();
        programa.inicio();
    }

    public void inicio() {
        final double CERO_ABSOLUTO_CELSIUS = -273.15;
        final double CERO_ABSOLUTO_FAHRENHEIT = -459.67;

        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(Locale.US);

        double celsius = leerTemperatura(
                teclado,
                "Introduce los grados Celsius: ",
                CERO_ABSOLUTO_CELSIUS);

        double resultadoFahrenheit =
                convertirCelsiusAFahrenheit(celsius);

        System.out.printf(
                Locale.US,
                "%.2f Celsius = %.2f Fahrenheit%n",
                celsius,
                resultadoFahrenheit);

        double fahrenheit = leerTemperatura(
                teclado,
                "Introduce los grados Fahrenheit: ",
                CERO_ABSOLUTO_FAHRENHEIT);

        double resultadoCelsius =
                convertirFahrenheitACelsius(fahrenheit);

        System.out.printf(
                Locale.US,
                "%.2f Fahrenheit = %.2f Celsius%n",
                fahrenheit,
                resultadoCelsius);

        teclado.close();
    }
    public double leerMedida(Scanner teclado,
                             String mensaje) {

        double medida = 0;
        boolean esValida = false;

        while (!esValida) {

            System.out.print(mensaje);

            if (teclado.hasNextDouble()) {

                medida = teclado.nextDouble();

                esValida =
                        Double.isFinite(medida)
                                && medida > 0;

            } else {

                teclado.next();
            }

            teclado.nextLine();

            if (!esValida) {
                System.out.println(
                        "Dato incorrecto. Escribe un número mayor que 0.");
            }
        }

        return medida;
    }

    public char leerOpcion(Scanner teclado) {
        String texto = "";
        boolean esValida = false;

        while (!esValida) {
            System.out.print(
                    "Escribe a (área) o v (volumen): ");

            texto = teclado.nextLine()
                    .trim()
                    .toLowerCase();

            esValida =
                    texto.equals("a")
                            || texto.equals("v");

            if (!esValida) {
                System.out.println(
                        "Opción incorrecta.");
            }
        }

        return texto.charAt(0);
    }

    public double leerTemperatura(Scanner teclado,
                                  String mensaje,
                                  double minimo) {

        double valor = 0;
        boolean esValido = false;

        while (!esValido) {
            System.out.print(mensaje);

            if (teclado.hasNextDouble()) {
                valor = teclado.nextDouble();

                if (valor >= minimo) {
                    esValido = true;
                } else {
                    System.out.println(
                            "Error: no puede ser inferior a "
                                    + minimo);
                }
            } else {
                teclado.next();
                System.out.println(
                        "Error: debes escribir un número.");
            }
        }

        return valor;
    }

    /**
     * Convierte una temperatura de grados Celsius a grados Fahrenheit.
     *
     * @param celsius temperatura en grados Celsius
     * @return temperatura en grados Fahrenheit
     */
    public double convertirCelsiusAFahrenheit(double celsius) {
        double fahrenheit = (9.0 / 5) * celsius + 32;
        return fahrenheit;
    }

    /**
     * Convierte una temperatura de grados Fahrenheit a grados Celsius.
     *
     * @param fahrenheit temperatura en grados Fahrenheit
     * @return temperatura en grados Celsius
     */
    public double convertirFahrenheitACelsius(double fahrenheit) {
        double celsius = (5.0 / 9) * (fahrenheit - 32);
        return celsius;
    }
}