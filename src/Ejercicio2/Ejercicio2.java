import java.util.Arrays;

/**
 * Ejercicio 02: calcula el número de aciertos en la primitiva.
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
        System.out.println("Número de aciertos: " + aciertos);
    }
    /**
     * Pide al usuario los números de su apuesta, validando rango y repetidos.
     *
     * @return vector con la apuesta del usuario
     **/
    public int[] pedirApuesta() {
        int[] apuesta = new int[CANTIDAD];
        int rellenados = 0;

        while (rellenados < CANTIDAD) {
            int numero = Teclado.leerEnteroEnRango(
                    "Número " + (rellenados + 1) + " (" + MIN + "-" + MAX + "): ", MIN, MAX);
            if (contiene(apuesta, rellenados, numero)) {
                System.out.println("Error: ya has introducido ese número.");
            } else {
                apuesta[rellenados] = numero;
                rellenados++;
            }
        }
        return apuesta;
        /**
         * Genera aleatoriamente los números del sorteo sin repetir ninguno.
         *
         * @return vector con los números del sorteo
         **/
        public int[] generarSorteo() {
            int[] sorteo = new int[CANTIDAD];
            int rellenados = 0;

            while (rellenados < CANTIDAD) {
                int numero = (int) (Math.random() * (MAX - MIN + 1)) + MIN;
                if (!contiene(sorteo, rellenados, numero)) {
                    sorteo[rellenados] = numero;
                    rellenados++;
                }
            }
            return sorteo;
        }
        /**
         * Comprueba si un número está entre las primeras posiciones de un vector.
         *
         * @param vector el vector donde buscar
         * @param hasta cantidad de posiciones a revisar desde el inicio
         * @param numero el número buscado
         * @return true si el número aparece, false en caso contrario
         **/
        public boolean contiene(int[] vector, int hasta, int numero) {
            for (int i = 0; i < hasta; i++) {
                if (vector[i] == numero) {
                    return true;
                }
            }
            return false;
        }
        /**
         * Cuenta cuántos números de la apuesta están en el sorteo.
         *
         * @param apuesta vector con los números del usuario
         * @param sorteo vector con los números del sorteo
         * @return número de aciertos
         */
        public int contarAciertos(int[] apuesta, int[] sorteo) {
            int aciertos = 0;
            for (int i = 0; i < apuesta.length; i++) {
                if (contiene(sorteo, sorteo.length, apuesta[i])) {
                    aciertos++;
                }
            }
            return aciertos;
        }
    }
}