import java.util.Arrays;

/**
 * Ejercicio 2: calcula el número de aciertos en la primitiva.
 * El usuario introduce 6 números y el ordenador genera aleatoriamente
 * los 6 números del sorteo (valores entre 0 y 49).
 **/

public class Ejercicio2 {

    private static final int CANTIDAD = 6;
    private static final int MIN = 0;
    private static final int MAX = 49;

    public static void main(String[] args) {
        Ejercicio2 programa = new Ejercicio2();
        programa.inicio();
    }

    public void inicio() {
        int[] apuesta = pedirApuesta();
        int[] sorteo = generarSorteo();

        System.out.println("Tu apuesta:   " + Arrays.toString(apuesta));
        System.out.println("Sorteo:       " + Arrays.toString(sorteo));

        int aciertos = contarAciertos(apuesta, sorteo);
        System.out.println("Número de aciertos: " + aciertos); }

    public int[] pedirApuesta() {

    }

    public boolean contiene(int[] vector, int hasta, int numero) {
        for (int i = 0; i < hasta; i++) {
            if (vector[i] == numero) {
                return true;
            }
        }
        return false;
    }
}