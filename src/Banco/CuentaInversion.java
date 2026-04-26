package Banco;

// ============================================================
// TAREA 4 — Clase hija: CuentaInversion


public class CuentaInversion extends CuentaBancaria {

    // --- CAMPOS PROPIOS de CuentaInversion ---
    private double tasaAnual;                     // tasa de interés anual
    private int    plazoMeses;                    // cuántos meses dura la inversión
    private double penalizacionRetiroAnticipado;  // monto que se cobra si retiran antes

    // --- CONSTRUCTOR ---
    // super() inicializa los tres campos del padre.
    public CuentaInversion(String numeroCuenta, String titular, double saldo,
                           double tasaAnual, int plazoMeses,
                           double penalizacionRetiroAnticipado) {
        super(numeroCuenta, titular, saldo);
        this.tasaAnual = tasaAnual;
        this.plazoMeses = plazoMeses;
        this.penalizacionRetiroAnticipado = penalizacionRetiroAnticipado;
    }

    // --- SOBREESCRITURA de describir() ---
    // Muestra el plazo y la tasa anual adicionales al texto base.
    @Override
    public String describir() {
        return super.describir() + " | Plazo: " + plazoMeses + " meses · Tasa anual: " + tasaAnual + "%";
    }

    // --- SOBREESCRITURA de calcularComision() — versión sin parámetros ---

    @Override
    public double calcularComision() {
        return penalizacionRetiroAnticipado;
    }

    public double calcularComision(int mesesTranscurridos) {
        if (mesesTranscurridos >= plazoMeses) {
            // El plazo ya venció: el cliente puede retirar sin castigo
            return 0.0;
        } else {
            // Aún no venció el plazo: se aplica la penalización
            return penalizacionRetiroAnticipado;
        }
    }
    @Override
    public void realizarRetiro(double monto) {
        // Descontamos monto + penalización sin excepción
        setSaldo(getSaldo() - monto - penalizacionRetiroAnticipado);
        System.out.println("Retiro de inversión procesado. Penalización cobrada: $" + penalizacionRetiroAnticipado);
    }
}