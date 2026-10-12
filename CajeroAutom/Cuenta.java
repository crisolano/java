/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CajeroAutom;

/**
 *
 * @author solan
 */

public abstract class Cuenta {
    public static final int MAX_INTENTOS = 3;

    private String titular;
    private String pin;
    private double saldo;
    private int intentosFallidos = 0;
    private boolean bloqueada = false;

    public Cuenta(String pTitular, String pPin, double pSaldo) {
        this.titular = pTitular;
        this.pin = pPin;
        this.saldo = pSaldo;
    }

    public String getTitular() {
        return titular;
    }

    // Consultar saldo
    public double consultarSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getDisponible() {
        return saldo;
    }

    public boolean estaBloqueada() {
        return bloqueada;
    }

    public int getIntentosRestantes() {
        return MAX_INTENTOS - intentosFallidos;
    }

    public boolean validarPin(String pinIngresado) {
        if (bloqueada) {
            return false;
        }

        if (pin.equals(pinIngresado)) {
            intentosFallidos = 0;
            return true;
        }

        intentosFallidos++;
        if (intentosFallidos >= MAX_INTENTOS) {
            bloqueada = true;
        }
        return false;
    }

    public abstract String getTipo();

    public abstract void depositar(double monto);

    public abstract boolean retirar(double monto);
}