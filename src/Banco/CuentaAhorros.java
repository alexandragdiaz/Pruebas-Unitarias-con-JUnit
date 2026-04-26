package Banco;

// ============================================================
// TAREA 2 — Clase hija: CuentaAhorros


public class CuentaAhorros extends CuentaBancaria {

    // --- CAMPOS PROPIOS de CuentaAhorros ---
    // Estos campos no existen en el padre; son exclusivos de esta clase.
    private double tasaInteresMensual; // porcentaje, ej: 0.5 significa 0.5%
    private double saldoMinimo;        // monto mínimo que debe tener la cuenta

    // --- CONSTRUCTOR ---

    public CuentaAhorros(String numeroCuenta, String titular, double saldo,
                         double tasaInteresMensual, double saldoMinimo) {
        super(numeroCuenta, titular, saldo); // inicializa los campos del padre
        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }

    // --- SOBREESCRITURA de describir() ---

    @Override
    public String describir() {
        return super.describir() + " | Tasa mensual: " + tasaInteresMensual + "%";
    }

    // --- SOBREESCRITURA de calcularComision() ---

    @Override
    public double calcularComision() {
        if (getSaldo() >= saldoMinimo) {
            return 0.0;   // saldo saludable, no hay cobro
        } else {
            return 12000.0; // saldo bajo el mínimo → comisión de $12.000
        }
    }

    public void realizarRetiro(double monto, boolean esUrgente) {
        // Primero calculamos cómo quedaría el saldo tras el retiro
        double saldoTrasRetiro = getSaldo() - monto;

        if (esUrgente && saldoTrasRetiro < saldoMinimo) {
            setSaldo(saldoTrasRetiro - calcularComision());
            System.out.println("Retiro urgente procesado. Se cobró comisión por saldo bajo el mínimo.");
        } else {
            // Retiro normal (no urgente o no baja del mínimo): solo descuenta el monto
            setSaldo(saldoTrasRetiro);
        }
    }

    // --- MeTODO PROPIO: calcularInteresDelMes() ---

    public double calcularInteresDelMes() {
        return getSaldo() * tasaInteresMensual / 100;
    }
}
