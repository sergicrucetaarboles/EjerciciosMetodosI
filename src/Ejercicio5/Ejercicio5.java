import java.util.Locale;
import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Ejercicio5 programa = new Ejercicio5();
        programa.inicio();
    }


    public void inicio() {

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
}