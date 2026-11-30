package Ejercicio3;

/**
 * Ejercicio 3: calculadora con menú.
 * El programa pide dos valores, muestra un menú y calcula la operación
 * elegida. Hay un método por cada opción del menú.
 **/

public class Ejercicio3 {
    public static void main(String[] args) {

        Ejercicio3 programa = new Ejercicio3();
        programa.inicio();
    }
    public void inicio() {
        double a = Teclado.leerDecimal("Introduce el primer valor: ");
        double b = Teclado.leerDecimal("Introduce el segundo valor: ");

        mostrarMenu();
    }
}