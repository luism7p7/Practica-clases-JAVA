import javax.swing.*;

public class persona {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(12345678, 100.000f, "luis Miguel", "COP");

        String usuario = JOptionPane.showInputDialog("Por favor digitanos que servicio deseas utilizar. \n servicios: \n \"depositar\", \"retirar\", \"consultarSaldo\"");

        if (usuario.equals("depositar")) {
            String cantidadStr = JOptionPane.showInputDialog("Indicanos la cantidad que deseas depositar");
            Double cantidad = Double.parseDouble(cantidadStr);

            cuenta.depositar(cantidad);
        }

        if (usuario.equals("retirar")) {
            String cantidadStr = JOptionPane.showInputDialog("Indicanos la cantidad que deseas retirar");
            Double cantidad = Double.parseDouble(cantidadStr);
            cuenta.retirar(cantidad);
        }

        if (usuario.equals("consultarSaldo")) {
            cuenta.consultarSaldo();
        }

            System.out.println(cuenta);


        }
   }
