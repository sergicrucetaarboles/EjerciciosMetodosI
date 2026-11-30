public class Ejercicio6 {
    public void calculaCilindro(char tipo, double radio, double altura) {
        if (tipo == 'a') {
            double area = 2 * Math.PI * radio * (radio + altura);
            System.out.println("El área del cilindro es: " + area);
        } else {
            double volumen = Math.PI * radio * radio * altura;
            System.out.println("El volumen del cilindro es: " + volumen);
        }
    }

    public void inicio() {
        char tipo;
        do {
            tipo = Teclado.leerCaracter("¿Qué quieres calcular? 'a' (área) o 'v' (volumen): ");
            if (tipo != 'a' && tipo != 'v') {
                System.out.println("Error: introduce 'a' o 'v'.");
            }
        } while (tipo != 'a' && tipo != 'v');

        double radio;
        do {
            radio = Teclado.leerDouble("Introduce el radio: ");
            if (radio <= 0) {
                System.out.println("Error: el radio debe ser mayor que cero.");
            }
        } while (radio <= 0);

        double altura;
        do {
            altura = Teclado.leerDouble("Introduce la altura: ");
            if (altura <= 0) {
                System.out.println("Error: la altura debe ser mayor que cero.");
            }
        } while (altura <= 0);

        calculaCilindro(tipo, radio, altura);
    }

    public static void main(String[] args) {
        new Ejercicio6().inicio();
    }
}
