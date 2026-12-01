import Ejercicio2.Ejercicio2;
import Ejercicio3.Ejercicio3;
import Ejercicio4.Ejercicio4;
import Ejercicio5.Ejercicio5;

public class Main {
    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n=== EJERCICIOS MÉTODOS (I) ===");
            for (int i = 1; i <= 6; i++) {
                System.out.println(i + ". Ejecutar Ejercicio " + i);
            }
            System.out.println("0. Salir");
            opcion = Teclado.leerEntero("Elige una opción: ", 0, 6);

            switch (opcion) {
                case 1: Ejercicio1.main(new String[0]); break;
                case 2: Ejercicio2.main(new String[0]); break;
                case 3: Ejercicio3.main(new String[0]); break;
                case 4: Ejercicio4.main(new String[0]); break;
                case 5: Ejercicio5.main(new String[0]); break;
                case 6: Ejercicio6.main(new String[0]); break;
                case 0: System.out.println("Hasta luego."); break;
            }
        } while (opcion != 0);
    }
}