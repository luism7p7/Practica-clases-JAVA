public class CuentaBancaria {
    private long numeroCuenta;
    private String titular;
    private double saldo;
    private String tipoMoneda;



    public CuentaBancaria(long numeroCuenta, double saldo, String titular, String tipoMoneda) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
        this.tipoMoneda = tipoMoneda;

    }
}
