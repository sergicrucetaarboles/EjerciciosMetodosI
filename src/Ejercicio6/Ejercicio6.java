package Ejercicio6;
import java.util.Locale;

public class Ejercicio6 {

    public static void Ejercicio6(String[] args) {
        Ejercicio6 programa = new Ejercicio6();
        programa.inicio();
    }

    public void inicio() {
    }
    public void mostrarCalculoCilindro(char opcion,
                                       double radio,
                                       double altura) {

        switch (opcion) {
            case 'a':
                double area =
                        2 * Math.PI * radio * (radio + altura);

                System.out.printf(
                        Locale.US,
                        "Área del cilindro: %.2f%n",
                        area);
                break;

            case 'v':
                double volumen =
                        Math.PI * radio * radio * altura;

                System.out.printf(
                        Locale.US,
                        "Volumen del cilindro: %.2f%n",
                        volumen);
                break;

            default:
                System.out.println("Opción no válida.");
        }
    }
}