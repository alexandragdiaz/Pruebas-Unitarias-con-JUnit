package Banco;

public class CuentaBancaria {

// --- CAMPOS PRIVADOS ---

    private String numeroCuenta;
    private String titular;
    private double saldo;

    // --- CONSTRUCTOR ---
    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {

        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }
    // --- GETTERS ---
    public  String getNumeroCuenta() {
        return numeroCuenta;
    }
    public String getTitular() {
        return titular;
    }
    public double getSaldo() {
        return saldo;
    }


    // --- SETTER PROTEGIDO PARA SALDO ---
    protected void setSaldo(double nuevoSaldo) {
        this.saldo = nuevoSaldo;
    }

    // --- Meridi describir() ---
    public String describir() {
        return "Cuenta " + numeroCuenta + " Titular: " + titular + "Saldo: $" + saldo;
    }

    // --- meTODO calcularComision() ---
    public double calcularComision() {
        return 0.0;
    }

    // --- metodo realizarRetiro() ---
    public void realizarRetiro(double monto) {
        // Calculamos el nuevo saldo y lo actualizamos
        setSaldo(getSaldo() - monto);
    }
}