package Banco;


public class Main {

    public static void main(String[] args) {


        CuentaBancaria cuenta1 = new CuentaAhorros(
                "AH-001", "Laura Gómez",
                2_000_000.0,  // saldo inicial
                0.5,          // tasa mensual 0.5%
                500_000.0     // saldo mínimo $500.000
        );

        CuentaBancaria cuenta2 = new CuentaCorriente(
                "CC-002", "Empresa XYZ S.A.S.",
                5_000_000.0,  // saldo inicial
                8_000.0,      // comisión por transacción $8.000
                1_000_000.0   // límite de sobregiro $1.000.000
        );

        CuentaBancaria cuenta3 = new CuentaInversion(
                "INV-003", "Carlos Rueda",
                10_000_000.0, // saldo inicial
                12.5,         // tasa anual 12.5%
                24,           // plazo 24 meses
                200_000.0     // penalización por retiro anticipado $200.000
        );

        System.out.println("====== DESCRIPCIÓN DE CUENTAS ======");
        // --------------------------------------------------
        // POLIMORFISMO — describir()
        // --------------------------------------------------

        System.out.println(cuenta1.describir()); // ejecuta CuentaAhorros.describir()
        System.out.println(cuenta2.describir()); // ejecuta CuentaCorriente.describir()
        System.out.println(cuenta3.describir()); // ejecuta CuentaInversion.describir()

        System.out.println();
        System.out.println("====== COMISIONES DE CADA CUENTA ======");
        // --------------------------------------------------

        // los detalles internos de ninguna.
        System.out.println("Comisión cuenta ahorros   : $" + cuenta1.calcularComision());
        System.out.println("Comisión cuenta corriente : $" + cuenta2.calcularComision());
        System.out.println("Comisión cuenta inversión : $" + cuenta3.calcularComision());

        System.out.println();
        System.out.println("====== RETIROS DE $500.000 ======");
        // --------------------------------------------------
        // POLIMORFISMO — realizarRetiro()
        // --------------------------------------------------
        cuenta1.realizarRetiro(500_000.0);
        System.out.println("Saldo cuenta ahorros tras retiro   : $" + cuenta1.getSaldo());

        cuenta2.realizarRetiro(500_000.0);
        System.out.println("Saldo cuenta corriente tras retiro : $" + cuenta2.getSaldo());

        cuenta3.realizarRetiro(500_000.0);
        System.out.println("Saldo cuenta inversión tras retiro : $" + cuenta3.getSaldo());
    }
}
