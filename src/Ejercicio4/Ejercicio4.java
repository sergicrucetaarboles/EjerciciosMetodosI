public class Ejercicio4 {
    public double calcula_bonificacion(double venta) {
        if (venta < 20000) {
            return 7000 + venta * 0.02;
        }
        if (venta <= 50000) {
            return 15000 + venta * 0.03;
        }
        return 20000 + venta * 0.12;
    }

    public void inicio() {
        double venta;
        do {
            venta = Teclado.leerDouble("Introduce el importe de la venta: ");
            if (venta < 0) {
                System.out.println("Error: la venta no puede ser negativa.");
            }
        } while (venta < 0);

        System.out.println("La comisión del vendedor es: " + calcula_bonificacion(venta));
    }

    public static void main(String[] args) {
        new Ejercicio4().inicio();
    }
}
