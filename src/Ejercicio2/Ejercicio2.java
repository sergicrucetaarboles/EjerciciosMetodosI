import java.util.Random;

public class Ejercicio2 {
    public boolean contiene(int[] numeros, int numero) {
        for (int valor : numeros) {
            if (valor == numero) return true;
        }
        return false;
    }

    public int[] pedirApuesta() {
        int[] apuesta = crearVectorSinDatos();
        for (int i = 0; i < apuesta.length; i++) {
            int numero;
            do {
                numero = Teclado.leerEntero("Número " + (i + 1) + " de tu apuesta (0-49): ", 0, 49);
                if (contiene(apuesta, numero)) {
                    System.out.println("Error: ese número ya está en tu apuesta.");
                }
            } while (contiene(apuesta, numero));
            apuesta[i] = numero;
        }
        return apuesta;
    }

    public int[] generarSorteo() {
        int[] sorteo = crearVectorSinDatos();
        Random random = new Random();
        for (int i = 0; i < sorteo.length; i++) {
            int numero;
            do {
                numero = random.nextInt(50);
            } while (contiene(sorteo, numero));
            sorteo[i] = numero;
        }
        return sorteo;
    }

    private int[] crearVectorSinDatos() {
        int[] numeros = new int[6];
        java.util.Arrays.fill(numeros, -1);
        return numeros;
    }

    public int contarAciertos(int[] apuesta, int[] sorteo) {
        int aciertos = 0;
        for (int numero : apuesta) {
            if (contiene(sorteo, numero)) aciertos++;
        }
        return aciertos;
    }

    private void mostrar(String titulo, int[] numeros) {
        System.out.print(titulo + ": ");
        for (int i = 0; i < numeros.length; i++) {
            if (i > 0) System.out.print(" - ");
            System.out.print(numeros[i]);
        }
        System.out.println();
    }

    public void inicio() {
        int[] apuesta = pedirApuesta();
        int[] sorteo = generarSorteo();
        mostrar("Tu apuesta", apuesta);
        mostrar("Sorteo", sorteo);
        System.out.println("Número de aciertos: " + contarAciertos(apuesta, sorteo));
    }

    public static void main(String[] args) {
        new Ejercicio2().inicio();
    }
}