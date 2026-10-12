/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CajeroAutom;

import java.util.ArrayList;

/**
 *
 * @author solan
 */

public class Banco {
    private ArrayList<CuentaBancaria> cuentas = new ArrayList<>();

    // No permite dos cuentas con el mismo titular
    public boolean agregarCuenta(CuentaBancaria cuenta) {
        if (buscarCuenta(cuenta.getTitular()) != null) {
            return false;
        }
        cuentas.add(cuenta);
        return true;
    }

    // Devuelve la cuenta del titular, o null si no existe
    public CuentaBancaria buscarCuenta(String titular) {
        for (CuentaBancaria c : cuentas) {
            if (c.getTitular().equalsIgnoreCase(titular)) {
                return c;
            }
        }
        return null;
    }

    public boolean validarPin(String titular, String pin) {
        CuentaBancaria cuenta = buscarCuenta(titular);
        if (cuenta == null) {
            return false;
        }
        return cuenta.validarPin(pin);
    }
}