package CalculoEnvios;

public class Envios {

        // Función validarPeso
        public static boolean validarPeso (double peso){
            return (peso > 0 && peso <= 50);
        }
        // Función calcularTarifaBase
        public static double calcularTarifaBase (double peso){

            if (peso > 0 && peso <= 1) {
                return 5.0;
            } else if (peso > 1 && peso <= 5) {
                return 10.0;
            } else if (peso > 5 && peso <= 20) {
                return 20.0;
            } else if (peso > 20 && peso <= 50) {
                return 50.0;
            }
            return -1;
        }
        // Función calcularRecargoDistancia
        public static double calcularRecargoDistancia (int km){

            if (km < 10) {
                return 0;
            } else if (km <= 50) {
                return 5;
            } else if (km <= 200) {
                return 15;
            } else {
                return 30;
            }
        }
        // Función calcularRecargoTipo
        public static double calcularRecargoTipo (String tipo){

            switch (tipo.toLowerCase()) {
                case "normal":
                    return 0;
                case "express":
                    return 15;
                case "prioritario":
                    return 30;
                default:
                    return -1;
            }
        }
        // Función generarResumen
        public static String generarResumen ( double tarifa, double recargoDist,
        double recargoTipo){
            double total = tarifa + recargoDist + recargoTipo;

            String separador = "";
            for (int i = 0; i < 30; i++) {
                separador += "-";
            }
            String resumen = "";
            resumen += separador + "\n";
            resumen += "    TARIFA FINAL DEL ENVÍO\n";
            resumen += separador + "\n";
            resumen += "Tarifa base: $" + tarifa + "\n";
            resumen += "Recargo por distancia: $" + recargoDist + "\n";
            resumen += "Recargo por tipo: $" + recargoTipo + "\n";
            resumen += separador + "\n";
            resumen += "     TOTAL A PAGAR: $" + total + "\n";
            resumen += separador;
            return resumen;
        }
    }





