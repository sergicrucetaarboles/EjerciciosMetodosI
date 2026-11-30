public class Ejercicio5 {
    private static final double CERO_ABSOLUTO_C = -273.15;
    private static final double CERO_ABSOLUTO_F = -459.67;

    public double celsiusAFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32;
    }

    public double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    public void inicio() {
        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");
        int opcion = Teclado.leerEntero("Elige una opción (1-2): ", 1, 2);

        if (opcion == 1) {
            double celsius;
            do {
                celsius = Teclado.leerDouble("Temperatura en °C: ");
                if (celsius < CERO_ABSOLUTO_C) {
                    System.out.println("Error: está por debajo del cero absoluto.");
                }
            } while (celsius < CERO_ABSOLUTO_C);

            System.out.println(celsius + " °C = " + celsiusAFahrenheit(celsius) + " °F");
        } else {
            double fahrenheit;
            do {
                fahrenheit = Teclado.leerDouble("Temperatura en °F: ");
                if (fahrenheit < CERO_ABSOLUTO_F) {
                    System.out.println("Error: está por debajo del cero absoluto.");
                }
            } while (fahrenheit < CERO_ABSOLUTO_F);

            System.out.println(fahrenheit + " °F = " + fahrenheitACelsius(fahrenheit) + " °C");
        }
    }

    public static void main(String[] args) {
        new Ejercicio5().inicio();
    }
}
