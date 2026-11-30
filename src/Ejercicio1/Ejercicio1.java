/**
 * Ejercicio 1: el usuario introduce un número y el programa indica
 * si es par o impar mediante un método que decide si un número es par.
 **/

package Ejercicio1;

public class Ejercicio1 {
    public static void Main(String[] args) {
        Ejercicio1 programa = new Ejercicio1();
        programa.inicio();

    }

    public void inicio() {
        int numero = Teclado.leerEntero("Introduce un número entero: ");

        if (esPar(numero)) {
            System.out.println("El número " + numero + " es par.");
        } else {
            System.out.println("El número " + numero + " es impar.");
        }
        /**
         * Decide si un número entero es par.
         * @param numero el número a comprobar
         * @return true si el número es par, false si es impar
         **/
    }

    public boolean esPar(int numero) {
        return numero % 2 == 0;
    }
}