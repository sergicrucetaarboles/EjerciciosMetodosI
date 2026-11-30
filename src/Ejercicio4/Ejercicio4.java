package Ejercicio4;

/**
 * Ejercicio 4: bonificación de un vendedor.
 * La comisión depende del importe de la venta:
 * menos de 20.000: 7.000 + 2 %; de 20.000 a 50.000: 15.000 + 3 %;
 * más de 50.000: 20.000 + 12 %.
 **/

public class Ejercicio4 {
    public static void main(String[] args) {

        Ejercicio4 programa = new Ejercicio4();

        public void inicio() {
            programa.inicio();
        }

        public void inicio() {
            double venta = Teclado.leerDecimalPositivo( "Introduce el importe de la venta: ");
            double comision = calcula_bonificacion(venta);
            System.out.println( "La comisión del vendedor es: " + comision);
        }

        /**
         * Calcula la comisión de un vendedor según el importe de la venta.
         * Menos de 20.000: 7.000 + 2 %. De 20.000 a 50.000: 15.000 + 3 %.
         * Más de 50.000: 20.000 + 12 %.
         *
         * @param venta importe de la venta
         * @return la comisión total (bonificación fija más porcentaje)
         **/
        public double calcula_bonificacion(double venta) {
            double comision;
            if (venta < 20000) {
                comision = 7000 + venta * 0.02;
            }
            else if (venta <= 50000) {
                comision = 15000 + venta * 0.03;
            } else {
                comision = 20000 + venta * 0.12;
            }
            return comision;
        }
    }
}