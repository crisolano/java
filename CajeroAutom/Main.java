/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CajeroAutom;

import java.util.Scanner; 

/**
 *
 * @author solan
 */


public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final Banco banco = new Banco();

    public Main() {
        // Cuentas de prueba (titular, pin, saldo)
        banco.agregarCuenta(new CuentaAhorro("Ana", "1234", 500000));
        banco.agregarCuenta(new CuentaCorriente("Luis", "4321", 300000, 200000));
        banco.agregarCuenta(new CuentaBancaria("Sara", "1111", 100000));
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero.");
            }
        }
    }

    // Lee un monto numerico mayor que 0
    private double leerMontoPositivo(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje).replace(',', '.');

            if (!texto.matches("\\d+(\\.\\d+)?")) {
                System.out.println("Debe ingresar un numero valido.");
                continue;
            }

            double monto = Double.parseDouble(texto);
            if (monto <= 0 || Double.isInfinite(monto)) {
                System.out.println("El monto debe ser mayor que 0.");
                continue;
            }
            return monto;
        }
    }

    private boolean validarPin(CuentaBancaria cuenta) {
        if (cuenta.estaBloqueada()) {
            System.out.println("La cuenta esta bloqueada. Comuniquese con el banco.");
            return false;
        }

        while (!cuenta.estaBloqueada()) {
            String pin = leerTexto("Ingrese su pin: ");

            if (banco.validarPin(cuenta.getTitular(), pin)) {
                System.out.println("Acceso permitido.");
                return true;
            }

            if (!cuenta.estaBloqueada()) {
                System.out.println("Pin incorrecto. Intentos restantes: "
                        + cuenta.getIntentosRestantes());
            }
        }

        System.out.println("Demasiados intentos. Cuenta bloqueada.");
        return false;
    }

    public void iniciar() {
        System.out.println("    CAJERO ELECTRONICO   ");

        boolean encendido = true;

        while (encendido) {
            String titular = leerTexto("\nIngrese el titular (o 'apagar' para cerrar el cajero): ");

            if (titular.equalsIgnoreCase("apagar")) {
                encendido = false;
            } else {
                CuentaBancaria cuenta = banco.buscarCuenta(titular);

                if (cuenta == null) {
                    System.out.println("No existe una cuenta con ese titular.");
                } else if (validarPin(cuenta)) {
                    mostrarMenu(cuenta);
                }
            }
        }

        System.out.println("Cajero apagado.");
    }

    private void mostrarMenu(CuentaBancaria cuenta) {
        System.out.println("\nBienvenido/a " + cuenta.getTitular() + " (" + cuenta.getTipo() + ")");

        int opcion;

        do {
            System.out.println("\n==== MENU DEL CAJERO =====");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Transferir dinero");
            System.out.println("5. Consultar movimientos");
            System.out.println("6. Mostrar estadisticas");
            System.out.println("7. Salir\n");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    consultarSaldo(cuenta);
                    break;
                case 2:
                    depositar(cuenta);
                    break;
                case 3:
                    retirar(cuenta);
                    break;
                case 4:
                    transferir(cuenta);
                    break;
                case 5:
                    cuenta.mostrarMovimientos();
                    break;
                case 6:
                    cuenta.mostrarEstadisticas();
                    break;
                case 7:
                    System.out.println("Gracias por usar el cajero.");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
                    System.out.println("Seleccione una opcion entre 1 y 7");
            }
        } while (opcion != 7);
    }

    private void consultarSaldo(CuentaBancaria cuenta) {
        System.out.println("Saldo actual: " + cuenta.consultarSaldo());

        // Solo aparece cuando hay sobregiro disponible (cuenta corriente)
        if (cuenta.getDisponible() != cuenta.consultarSaldo()) {
            System.out.println("Disponible (incluye sobregiro): " + cuenta.getDisponible());
        }
    }

    private void depositar(CuentaBancaria cuenta) {
        double monto = leerMontoPositivo("Ingrese el monto del deposito: ");

        cuenta.depositar(monto);

        System.out.println("Deposito realizado correctamente.");
        System.out.println("Nuevo saldo: " + cuenta.consultarSaldo());
    }

    private void retirar(CuentaBancaria cuenta) {
        double monto = leerMontoPositivo("Ingrese el monto a retirar: ");

        if (cuenta.retirar(monto)) {
            System.out.println("Retiro realizado exitosamente.");
            System.out.println("Nuevo saldo: " + cuenta.consultarSaldo());
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    private void transferir(CuentaBancaria cuenta) {
        String titularDestino = leerTexto("Titular de la cuenta destino: ");
        CuentaBancaria destino = banco.buscarCuenta(titularDestino);

        if (destino == null) {
            System.out.println("No existe una cuenta con ese titular.");
            return;
        }
        if (destino == cuenta) {
            System.out.println("No puede transferir a su propia cuenta.");
            return;
        }

        double monto = leerMontoPositivo("Ingrese el monto a transferir: ");

        if (cuenta.transferir(destino, monto)) {
            System.out.println("Transferencia realizada a " + destino.getTitular() + ".");
            System.out.println("Nuevo saldo: " + cuenta.consultarSaldo());
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public static void main(String[] args) {
        Main cajero = new Main();
        cajero.iniciar();
        cajero.scanner.close();
    }
}
