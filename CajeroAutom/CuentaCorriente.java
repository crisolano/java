/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CajeroAutom;

/**
 *
 * @author solan
 */

public class CuentaCorriente extends CuentaBancaria {
    private double limiteSobregiro;

    public CuentaCorriente(String titular, String pin, double saldo, double limiteSobregiro) {
        super(titular, pin, saldo);
        this.limiteSobregiro = limiteSobregiro;
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    @Override
    public String getTipo() {
        return "Cuenta corriente";
    }

    // Se puede retirar hasta el saldo mas el limite de sobregiro.
    // retirar() y transferir() de CuentaBancaria ya usan este valor.
    @Override
    public double getDisponible() {
        return consultarSaldo() + limiteSobregiro;
    }
}