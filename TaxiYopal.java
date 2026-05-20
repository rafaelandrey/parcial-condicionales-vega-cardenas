import java.util.Scanner;

public class TaxiYopal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // =========================
        // 1. ENTRADA DE DATOS
        // =========================

        System.out.println("===== TAXIYOPAL S.A.S =====");

        System.out.print("Tipo de vehiculo (1-3): ");
        int V = entrada.nextInt();

        System.out.print("Kilometros del viaje: ");
        double km = entrada.nextDouble();

        System.out.print("Hora del viaje (0-23): ");
        int hora = entrada.nextInt();

        System.out.print("Domingo o festivo (S/N): ");
        String D = entrada.next().toUpperCase();

        System.out.print("Lluvia fuerte (S/N): ");
        String L = entrada.next().toUpperCase();

        System.out.print("Viaje rural (S/N): ");
        String R = entrada.next().toUpperCase();

        System.out.print("Tipo de pasajero (1-4): ");
        int P = entrada.nextInt();

        System.out.print("Edad del pasajero: ");
        int edad = entrada.nextInt();

        // =========================
        // 2. VALIDACIONES
        // =========================

        if (V < 1 || V > 3) {

            System.out.println("Tipo de vehiculo no valido");

        } else if (km <= 0) {

            System.out.println("Distancia invalida");

        } else if (hora < 0 || hora > 23) {

            System.out.println("Hora invalida");

        } else if ((!D.equals("S") && !D.equals("N")) ||
                   (!L.equals("S") && !L.equals("N")) ||
                   (!R.equals("S") && !R.equals("N"))) {

            System.out.println("Respuesta S/N invalida");

        } else if (P < 1 || P > 4) {

            System.out.println("Tipo de pasajero no valido");

        } else if (edad < 0 || edad > 120) {

            System.out.println("Edad fuera de rango");

        } else {

            // =========================
            // 3. TARIFA BASE
            // =========================

            double tarifaKm = 0;
            double tarifaMinima = 0;
            String tipoVehiculo = "";

            // Cadena if - else if - else
            if (V == 1) {

                tarifaKm = 1200;
                tarifaMinima = 5000;
                tipoVehiculo = "Motocarro";

            } else if (V == 2) {

                tarifaKm = 2000;
                tarifaMinima = 8000;
                tipoVehiculo = "Automovil";

            } else {

                tarifaKm = 2800;
                tarifaMinima = 12000;
                tipoVehiculo = "Camioneta 4x4";
            }

            // Calcular subtotal
            double subtotal = km * tarifaKm;

            boolean tarifaMinimaAplicada = false;

            // if simple
            if (subtotal < tarifaMinima) {

                subtotal = tarifaMinima;
                tarifaMinimaAplicada = true;
            }

            // =========================
            // 4. RECARGOS
            // =========================

            double porcentajeRecargo = 0;

            // Uso de operador ||
            if (hora >= 22 || hora < 5) {

                porcentajeRecargo += 20;
            }

            if (D.equals("S")) {

                porcentajeRecargo += 15;
            }

            if (L.equals("S")) {

                porcentajeRecargo += 10;
            }

            if (R.equals("S")) {

                porcentajeRecargo += 25;
            }

            double valorRecargo = subtotal * (porcentajeRecargo / 100);

            double totalConRecargo = subtotal + valorRecargo;

            // =========================
            // 5. DESCUENTO
            // =========================

            double porcentajeDescuento = 0;
            String tipoPasajero = "";

            if (P == 1) {

                porcentajeDescuento = 10;
                tipoPasajero = "Pasajero frecuente";

            } else if (P == 2) {

                porcentajeDescuento = 8;
                tipoPasajero = "Estudiante";

            } else if (P == 3) {

                // Condicional anidada
                if (edad >= 60) {

                    porcentajeDescuento = 12;
                    tipoPasajero = "Adulto mayor";

                } else {

                    System.out.println("Inconsistencia: edad no corresponde a adulto mayor");

                    P = 4;
                    porcentajeDescuento = 0;
                    tipoPasajero = "Pasajero ocasional";
                }

            } else {

                porcentajeDescuento = 0;
                tipoPasajero = "Pasajero ocasional";
            }

            double valorDescuento = totalConRecargo * (porcentajeDescuento / 100);

            double totalFinal = totalConRecargo - valorDescuento;

            // =========================
            // 6. TARIFA SOLIDARIA
            // =========================

            boolean tarifaSolidaria = false;

            // Uso de operador &&
            if (R.equals("N") && totalFinal < tarifaMinima) {

                totalFinal = tarifaMinima;
                tarifaSolidaria = true;
            }

            // =========================
            // 7. RECIBO FINAL
            // =========================

            System.out.println("\n===== RECIBO DEL VIAJE =====");

            System.out.println("Vehiculo: " + tipoVehiculo);

            System.out.println("Kilometros recorridos: " + (int)km);

            System.out.println("Subtotal tarifa base: $" + (int)subtotal);

            if (tarifaMinimaAplicada) {

                System.out.println("Se aplico tarifa minima");

            } else {

                System.out.println("No fue necesaria tarifa minima");
            }

            System.out.println("Porcentaje total recargo: " + (int)porcentajeRecargo + "%");

            System.out.println("Valor recargos: $" + (int)valorRecargo);

            System.out.println("Valor con recargos: $" + (int)totalConRecargo);

            System.out.println("Tipo pasajero: " + tipoPasajero);

            System.out.println("Porcentaje descuento: " + (int)porcentajeDescuento + "%");

            System.out.println("Valor descuento: $" + (int)valorDescuento);

            System.out.println("TOTAL FINAL A PAGAR: $" + (int)totalFinal);

            if (tarifaSolidaria) {

                System.out.println("Se aplico tarifa solidaria minima");
            }

        }

        entrada.close();
    }
}
