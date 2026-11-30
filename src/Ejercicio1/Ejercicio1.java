/**
 * Ejercicio 1: el usuario introduce un número y el programa indica
 * si es par o impar mediante un método que decide si un número es par.
 **/
public class Ejercicio1 {

    public static void main(String[] args) {
        Ejercicio1 programa = new Ejercicio1();
        programa.inicio();
    }

    public void inicio() {

        System.out.println("\nEjercicio 01: Comprobar si un Número es Par o Impar.");
        int numero = Teclado.leerEntero("Introduce un Número Entero: ");

        if (esPar(numero)) {
            System.out.println("El Número " + numero + " es Par.");
        } else {
            System.out.println("El Número " + numero + " es Impar.");
        }
    }

    /**
     * Decide si un número entero es par.
     *
     * @param numero el número a comprobar
     * @return true si el número es par, false si es impar
     */
    public boolean esPar(int numero) {
        return numero % 2 == 0;
    }
}