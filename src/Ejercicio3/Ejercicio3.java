package Ejercicio3;

/**
 * Ejercicio 3: calculadora con menú.
 * El programa pide dos valores, muestra un menú y calcula la operación elegida.
 */
public class Ejercicio3 {

    public static void main(String[] args) {
        Ejercicio3 programa = new Ejercicio3();
        programa.inicio();
    }

    public void inicio() {
        System.out.println("\nBienvenido a la calculadora con menú.");
        double a = Teclado.leerDecimal("Introduce el primer valor: ");
        double b = Teclado.leerDecimal("Introduce el segundo valor: ");

        mostrarMenu();
        int opcion = Teclado.leerEnteroEnRango("Elige una opción (1-5): ", 1, 5);

        if (opcion == 4 && b == 0) {
            System.out.println("Error: no se puede dividir entre cero.");
            return;
        }

        double resultado;
        switch (opcion) {
            case 1:
                resultado = suma(a, b);
                break;
            case 2:
                resultado = resta(a, b);
                break;
            case 3:
                resultado = producto(a, b);
                break;
            case 4:
                resultado = division(a, b);
                break;
            default:
                resultado = exponencial(a, b);
                break;
        }

        System.out.println("Resultado: " + resultado);
    }

    /** Muestra por consola el menú de operaciones. */
    public void mostrarMenu() {
        System.out.println("MENÚ:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Producto");
        System.out.println("4. División");
        System.out.println("5. Exponencial");
    }

    /**
     * Suma dos valores.
     *
     * @param a primer sumando
     * @param b segundo sumando
     * @return la suma de a y b
     */
    public double suma(double a, double b) {
        return a + b;
    }

    /**
     * Resta dos valores.
     *
     * @param a minuendo
     * @param b sustraendo
     * @return la resta a - b
     */
    public double resta(double a, double b) {
        return a - b;
    }

    /**
     * Multiplica dos valores.
     *
     * @param a primer factor
     * @param b segundo factor
     * @return el producto de a y b
     */
    public double producto(double a, double b) {
        return a * b;
    }

    /**
     * Divide dos valores.
     *
     * @param a dividendo
     * @param b divisor (debe ser distinto de cero)
     * @return el cociente a / b
     */
    public double division(double a, double b) {
        return a / b;
    }

    /**
     * Eleva una base a un exponente.
     *
     * @param base la base
     * @param exponente el exponente
     * @return la base elevada al exponente
     */
    public double exponencial(double base, double exponente) {
        return Math.pow(base, exponente);
    }
}