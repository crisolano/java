/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AgendaContactos;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author solan
 */

public class Main {
    Scanner scanner = new Scanner(System.in);
    Agenda agenda = new Agenda();

    public void mostrarMenu() {
        int cargados = agenda.cargarDesdeArchivo();
        if (cargados > 0) {
            System.out.println("Se cargaron " + cargados + " contactos guardados.");
        }

        int opcion;

        do {
            System.out.println("\n==== AGENDA CONTACTOS =====");
            System.out.println("1. Registrar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Mostrar contactos");
            System.out.println("4. Mostrar contactos por grupo");
            System.out.println("5. Eliminar contacto");
            System.out.println("6. Guardar agenda");
            System.out.println("7. Salir\n");
            System.out.print("Seleccione una opcion: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Debe ingresar un numero.");
                scanner.next();
                System.out.print("Seleccione una opcion: ");
            }

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    registrarContacto();
                    break;
                case 2:
                    buscarContacto();
                    break;
                case 3:
                    agenda.mostrarTodos();
                    break;
                case 4:
                    mostrarPorGrupo();
                    break;
                case 5:
                    eliminarContacto();
                    break;
                case 6:
                    if (agenda.guardarEnArchivo()) {
                        System.out.println("Agenda guardada.");
                    }
                    break;
                case 7:
                    if (agenda.guardarEnArchivo()) {
                        System.out.println("Agenda guardada.");
                    }
                    System.out.println("Saliendo de la agenda...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 7);
    }

    public void registrarContacto() {
        scanner.nextLine(); 

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Telefono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Grupo (Familia, Trabajo, Amigos... o Enter para 'Sin grupo'): ");
        String grupo = scanner.nextLine().trim();
        if (grupo.isEmpty()) {
            grupo = "Sin grupo";
        }

        agenda.agregarContacto(new Contacto(nombre, telefono, email, grupo));
    }

    public void buscarContacto() {
        scanner.nextLine(); 
        System.out.print("Ingrese el nombre (o parte del nombre) a buscar: ");
        String texto = scanner.nextLine().trim();

        if (texto.isEmpty()) {
            System.out.println("Debe escribir algo para buscar.");
            return;
        }

        ArrayList<Contacto> resultados = agenda.buscarContacto(texto);

        if (resultados.isEmpty()) {
            System.out.println("No hay contactos que coincidan con '" + texto + "'.");
            return;
        }

        System.out.println("\nSe encontraron " + resultados.size() + " contacto(s):");
        for (Contacto c : resultados) {
            System.out.println("----------------------");
            c.mostrarInfo();
        }
    }

    public void mostrarPorGrupo() {
        scanner.nextLine();

        System.out.print("Ingrese el grupo: ");
        String grupo = scanner.nextLine().trim();

        if (grupo.isEmpty()) {
            System.out.println("Debe escribir un grupo.");
            return;
        }

        agenda.mostrarContactosPorGrupo(grupo);
    }

    public void eliminarContacto() {
        scanner.nextLine(); 

        System.out.print("Ingrese el nombre del contacto a eliminar: ");
        String nombre = scanner.nextLine().trim();

        agenda.eliminarContacto(nombre);
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.mostrarMenu();
        app.scanner.close();
    }
}