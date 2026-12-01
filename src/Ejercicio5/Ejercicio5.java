public class Ejercicio5 {

    public static void main(String[] args) {
        Ejercicio5 programa = new Ejercicio5();
        programa.inicio();
    }

    public void inicio() {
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
    }
}