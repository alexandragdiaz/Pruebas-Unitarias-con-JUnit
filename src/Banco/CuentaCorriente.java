package Banco;
// ============================================================
// TAREA 3 — Clase hija: CuentaCorriente

public class CuentaCorriente extends CuentaBancaria {

    // --- CAMPOS PROPIOS de CuentaCorriente ---
    private double comisionPorTransaccion;
    private double limiteSobregiro;

    // --- CONSTRUCTOR ---

    public CuentaCorriente(String numeroCuenta, String titular, double saldo,
                           double comisionPorTransaccion, double limiteSobregiro) {
        super(numeroCuenta, titular, saldo);
        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSobregiro = limiteSobregiro;
    }

    // --- SOBREESCRITURA de describir() ---
    @Override
    public String describir() {
        return super.describir() + " | Comisión por transacción: $" + comisionPorTransaccion;
    }

    // --- SOBREESCRITURA de calcularComision() ---

    @Override
    public double calcularComision() {
        return comisionPorTransaccion;
    }

    // --- SOBREESCRITURA de realizarRetiro() ---

    @Override
    public void realizarRetiro(double monto) {
        // Calculamos cuánto quedaría si se hace el retiro más la comisión
        double saldoResultante = getSaldo() - monto - comisionPorTransaccion;


        if (saldoResultante < -limiteSobregiro) {
            // El retiro excedería el sobregiro autorizado → no se procesa
            System.out.println("Retiro no posible: supera el límite de sobregiro de $" + limiteSobregiro);
        } else {
            // El retiro es válido: descontamos monto + comisión
            setSaldo(saldoResultante);
            System.out.println("Retiro procesado. Comisión cobrada: $" + comisionPorTransaccion);
        }
    }
}