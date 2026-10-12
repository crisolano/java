/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CajeroAutom;

import java.util.ArrayList;
import java.util.Locale;
/**
 *
 * @author solan
 */

public class CuentaBancaria extends Cuenta {
    private static final int MAX_MOVIMIENTOS = 5;

    private int cantidadRetiros;
    private int cantidadDepositos;
    private double totalRetirado;
    private double totalDepositado;
    private ArrayList<String> movimientos = new ArrayList<>();

    public CuentaBancaria(String titular, String pin, double saldo) {
        super(titular, pin, saldo);
        this.cantidadRetiros = 0;
        this.cantidadDepositos = 0;
        this.totalRetirado = 0;
        this.totalDepositado = 0;
    }


    public int getCantidadRetiros() {
        return cantidadRetiros;
    }

    public int getCantidadDepositos() {
        return cantidadDepositos;
    }

    public double getTotalRetirado() {
        return totalRetirado;
    }

    public double getTotalDepositado() {
        return totalDepositado;
    }

    @Override
    public String getTipo() {
        return "Cuenta bancaria";
    }

    protected static String dinero(double monto) {
        return String.format(Locale.US, "%.2f", monto);
    }

    protected void registrarMovimiento(String texto) {
        movimientos.add(texto);
        if (movimientos.size() > MAX_MOVIMIENTOS) {
            movimientos.remove(0); // se descarta el mas antiguo
        }
    }

    public void mostrarMovimientos() {
        System.out.println("\nUltimos movimientos (mas reciente primero)");
        if (movimientos.isEmpty()) {
            System.out.println("- Todavia no hay movimientos.");
            return;
        }
        for (int i = movimientos.size() - 1; i >= 0; i--) {
            System.out.println("- " + movimientos.get(i));
        }
    }

    //--------------------------------------------------------------
    // OPERACIONES
    //--------------------------------------------------------------

    @Override
    public void depositar(double monto) {
        if (monto <= 0) {
            return;
        }
        setSaldo(consultarSaldo() + monto);
        cantidadDepositos++;
        totalDepositado += monto;
        registrarMovimiento("Deposito: +$" + dinero(monto));
    }

    @Override
    public boolean retirar(double monto) {
        if (monto <= 0 || monto > getDisponible()) {
            return false;
        }
        setSaldo(consultarSaldo() - monto);
        cantidadRetiros++;
        totalRetirado += monto;
        registrarMovimiento("Retiro: -$" + dinero(monto));
        return true;
    }

    public boolean transferir(CuentaBancaria cuentaDestino, double monto) {
        if (cuentaDestino == null || cuentaDestino == this) {
            return false;
        }
        if (monto <= 0 || monto > getDisponible()) {
            return false;
        }

        setSaldo(consultarSaldo() - monto);
        registrarMovimiento("Transferencia a " + cuentaDestino.getTitular()
                + ": -$" + dinero(monto));

        cuentaDestino.recibirTransferencia(getTitular(), monto);
        return true;
    }

    private void recibirTransferencia(String origen, double monto) {
        setSaldo(consultarSaldo() + monto);
        registrarMovimiento("Transferencia de " + origen + ": +$" + dinero(monto));
    }

    public void mostrarEstadisticas() {
        System.out.println("\nEstadisticas Movimientos");
        System.out.println("- Cantidad Depositos: " + cantidadDepositos);
        System.out.println("- Cantidad Retiros: " + cantidadRetiros);
        System.out.println("- Total Depositado: " + totalDepositado);
        System.out.println("- Total Retirado: " + totalRetirado);
    }
}
