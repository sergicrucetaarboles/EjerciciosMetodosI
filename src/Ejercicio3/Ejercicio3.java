public class Ejercicio3 {
    public double suma(double a, double b) { return a + b; }
    public double resta(double a, double b) { return a - b; }
    public double producto(double a, double b) { return a * b; }
    public double division(double a, double b) { return a / b; }
    public double exponencial(double base, double exponente) { return Math.pow(base, exponente); }

    public void inicio() {
        double primero = Teclado.leerDouble("Introduce el primer número: ");
        double segundo = Teclado.leerDouble("Introduce el segundo número: ");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Producto");
        System.out.println("4. División");
        System.out.println("5. Exponencial");
        int opcion = Teclado.leerEntero("Elige una opción (1-5): ", 1, 5);

        double resultado;
        switch (opcion) {
            case 1: resultado = suma(primero, segundo); break;
            case 2: resultado = resta(primero, segundo); break;
            case 3: resultado = producto(primero, segundo); break;
            case 4:
                if (segundo == 0) {
                    System.out.println("Error: no se puede dividir entre cero.");
                    return;
                }
                resultado = division(primero, segundo);
                break;
            default: resultado = exponencial(primero, segundo); break;
        }
        System.out.println("Resultado: " + resultado);
    }

    public static void main(String[] args) {
        new Ejercicio3().inicio();
    }
}