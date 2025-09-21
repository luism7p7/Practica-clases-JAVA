import javax.swing.*;

public class CuentaBancaria {
    private long numeroCuenta;
    private String titular;
    private double saldo;
    private String tipoMoneda;



    public CuentaBancaria(long numeroCuenta, Float saldo, String titular, String tipoMoneda) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
        this.tipoMoneda = tipoMoneda;

    }
    public void depositar(double cantidad){
        if(cantidad>0){
            saldo += cantidad;
            String cantidadStr = titular + " asociado con el numero de cuenta " + numeroCuenta +
                    "\nsu deposito ha sido realizado, \ncantidad :  " + cantidad + "mil" + " con tipo moneda " + tipoMoneda +
                    "\nsaldo actualizado : " + saldo;

            JOptionPane.showMessageDialog(null,cantidadStr);

        }
        else{
            JOptionPane.showMessageDialog(null,"Debe ingresar un numero valido y tambien mayor que cero");
        }
    }
    public void retirar(double cantidad){
        if(cantidad>0 && cantidad<=saldo){
            saldo -= cantidad;
            String cantidadStr = titular + " asociado con el numero de cuenta " + numeroCuenta +
                    "\nsu retiro ha sido realizado, \ncantidad :  " + cantidad + " mil" + " con tipo moneda " + tipoMoneda +
                    "\nsaldo actualizado : " + saldo;


            JOptionPane.showMessageDialog(null,cantidadStr);
        }
        else{
            JOptionPane.showMessageDialog(null,"saldo insuficiente");
        }
    }

    public void consultarSaldo(){
        String mensaje1 = "Saldo actual " + saldo + " " + tipoMoneda;

        JOptionPane.showMessageDialog(null, mensaje1);
    }

    public String getTitular() {
        return titular;
    }

    public long getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTipoMoneda() {
        return tipoMoneda;
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "numeroCuenta=" + numeroCuenta +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                ", tipoMoneda='" + tipoMoneda + '\'' +
                '}';
    }


}
