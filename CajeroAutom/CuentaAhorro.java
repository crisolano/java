/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CajeroAutom;

/**
 *
 * @author solan
 */

public class CuentaAhorro extends CuentaBancaria {
    // Interes que se suma a cada deposito (1%)
    private static final double INTERES = 0.01;

    public CuentaAhorro(String titular, String pin, double saldo) {
        super(titular, pin, saldo);
    }

    @Override
    public String getTipo() {
        return "Cuenta de ahorro";
    }

    @Override
    public void depositar(double monto) {
        if (monto <= 0) {
            return;
        }

        super.depositar(monto);

        double interes = monto * INTERES;
        setSaldo(consultarSaldo() + interes);
        registrarMovimiento("Interes por deposito: +$" + dinero(interes));
    }
}
