package CalculoEnvios;

import java.util.Scanner;

public class Main {

public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    double peso;

    do {
        System.out.print("Digite el peso (0–50 kg): ");
        peso = scanner.nextDouble();

        if (!Envios.validarPeso(peso)) {
            System.out.println("Peso inválido. Intente nuevamente.");
        }

    } while (!Envios.validarPeso(peso));

    System.out.print("Digite la distancia en km: ");
    int km = scanner.nextInt();
    scanner.nextLine();

    String tipo;
    double recargoTipo;

    do {
        System.out.print("Tipo de envío (normal / express / prioritario): ");
        tipo = scanner.nextLine();
        recargoTipo = Envios.calcularRecargoTipo(tipo);

        if (recargoTipo == -1) {
            System.out.println("Tipo inválido. Intente nuevamente.");
        }

    } while (recargoTipo == -1);

    double tarifaBase = Envios.calcularTarifaBase(peso);
    double recargoDist = Envios.calcularRecargoDistancia(km);

    String resumen = Envios.generarResumen(tarifaBase, recargoDist, recargoTipo);

    System.out.println("" + resumen);

    scanner.close();
}
}
