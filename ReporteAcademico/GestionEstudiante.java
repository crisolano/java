/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ReporteAcademico;

import java.util.Scanner;

/**
 *
 * @author crist
 */

public class GestionEstudiante {
    private Curso curso = new Curso();
    private Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        int cantidad = pedirCantidadEstudiantes();
        registrarEstudiantes(cantidad);
        mostrarEstadisticas();
        mostrarMenu();
        scanner.close();
    }



    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    // Lee un entero mayor o igual al minimo indicado
    private int leerEntero(String mensaje, int minimo) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                int numero = Integer.parseInt(texto);
                if (numero >= minimo) {
                    return numero;
                }
                System.out.println("Debe ser un numero mayor o igual a " + minimo + ".");
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    // Lee una nota entre 0 y 10
    private double leerNota(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje).replace(',', '.');

            if (!texto.matches("\\d+(\\.\\d+)?")) {
                System.out.println("Debe ingresar un numero valido.");
                continue;
            }

            double nota = Double.parseDouble(texto);
            if (nota < 0 || nota > 10) {
                System.out.println("La nota debe estar entre 0 y 10.");
                continue;
            }
            return nota;
        }
    }
     

    public int pedirCantidadEstudiantes() {
        return leerEntero("Ingrese la cantidad de estudiantes: ", 1);
    }

    public void registrarEstudiantes(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            System.out.println("\n--- Estudiante " + (i + 1) + " ---");
            curso.agregarEstudiante(crearEstudiante());
        }
    }

    public Estudiante crearEstudiante() {
        String nombre;

        while (true) {
            nombre = leerTexto("Nombre: ");

            if (nombre.isEmpty()) {
                System.out.println("El nombre es obligatorio.");
            } else if (curso.buscarEstudiante(nombre) != null) {
                System.out.println("Ya existe un estudiante con ese nombre.");
            } else {
                break;
            }
        }

        int faltas = leerEntero("Numero de faltas: ", 0);
        Estudiante estudiante = new Estudiante(nombre, faltas);

        pedirAsignaturas(estudiante);
        return estudiante;
    }

    public void pedirAsignaturas(Estudiante estudiante) {
        int cantidad = leerEntero("Cantidad de asignaturas: ", 1);

        for (int i = 0; i < cantidad; i++) {
            System.out.println("Asignatura " + (i + 1));
            String nombre;

            while (true) {
                nombre = leerTexto("  Nombre: ");

                if (nombre.isEmpty()) {
                    System.out.println("El nombre es obligatorio.");
                } else if (estudiante.buscarAsignatura(nombre) != null) {
                    System.out.println("Esa asignatura ya fue registrada.");
                } else {
                    break;
                }
            }

            double nota = leerNota("  Nota final (0 a 10): ");
            estudiante.agregarAsignatura(new Asignatura(nombre, nota));
        }
    }

    //--------------------------------------------------------------
    // MENU
    //--------------------------------------------------------------

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n==== REGISTRO ACADEMICO =====");
            System.out.println("1. Ver listado de estudiantes");
            System.out.println("2. Ver estadisticas del curso");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Modificar una nota");
            System.out.println("5. Guardar reporte en archivo");
            System.out.println("6. Salir\n");

            opcion = leerEntero("Seleccione una opcion: ", 0);

            switch (opcion) {
                case 1:
                    mostrarListado();
                    break;
                case 2:
                    mostrarEstadisticas();
                    break;
                case 3:
                    buscarEstudiante();
                    break;
                case 4:
                    modificarNota();
                    break;
                case 5:
                    guardarReporte();
                    break;
                case 6:
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion invalida. Seleccione una opcion entre 1 y 6.");
            }
        } while (opcion != 6);
    }

    public void mostrarListado() {
        System.out.println("\n===============================");
        System.out.println("   LISTADO DE ESTUDIANTES");
        System.out.println("===============================");

        for (Estudiante e : curso.getEstudiantes()) {
            e.mostrarInfo();
            System.out.println();
        }
    }

    public void mostrarEstadisticas() {
        System.out.println("\n===============================");
        System.out.println("     ESTADISTICAS DEL GRUPO     ");
        System.out.println("===============================");
        System.out.print(curso.obtenerEstadisticas());
    }

    public void buscarEstudiante() {
        String nombre = leerTexto("Nombre del estudiante a buscar: ");
        Estudiante e = curso.buscarEstudiante(nombre);

        if (e == null) {
            System.out.println("No existe un estudiante con ese nombre.");
        } else {
            System.out.println();
            e.mostrarInfo();
        }
    }

    public void modificarNota() {
        String nombreEstudiante = leerTexto("Nombre del estudiante: ");
        Estudiante e = curso.buscarEstudiante(nombreEstudiante);

        if (e == null) {
            System.out.println("No existe un estudiante con ese nombre.");
            return;
        }

        String nombreAsignatura = leerTexto("Nombre de la asignatura: ");

        if (e.buscarAsignatura(nombreAsignatura) == null) {
            System.out.println("Ese estudiante no tiene esa asignatura.");
            return;
        }

        double nuevaNota = leerNota("Nueva nota (0 a 10): ");

        if (curso.modificarNota(nombreEstudiante, nombreAsignatura, nuevaNota)) {
            System.out.println("Nota modificada.");
            System.out.println("Nuevo promedio de " + e.getNombre() + ": "
                    + Estudiante.formato(e.getPromedio()) + " (" + e.getEstado() + ")");
        }
    }

    public void guardarReporte() {
        String nombreArchivo = leerTexto("Nombre del archivo (sin extension): ");

        // Solo letras, numeros, guion y guion bajo: evita rutas como "../archivo"
        if (!nombreArchivo.matches("[\\w\\-]+(\\.txt)?")) {
            System.out.println("Nombre invalido. Use solo letras, numeros, '-' o '_'.");
            return;
        }

        if (curso.guardarReporte(nombreArchivo)) {
            System.out.println("Reporte guardado.");
        }
    }
}