/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ReporteAcademico;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
/**
 *
 * @author solan
 */

public class Curso {
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public int getCantidadEstudiantes() {
        return estudiantes.size();
    }

    // No permite dos estudiantes con el mismo nombre
    public boolean agregarEstudiante(Estudiante e) {
        if (buscarEstudiante(e.getNombre()) != null) {
            return false;
        }
        estudiantes.add(e);
        return true;
    }

    // Devuelve el estudiante con ese nombre, o null si no existe
    public Estudiante buscarEstudiante(String nombre) {
        for (Estudiante e : estudiantes) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }

    // Devuelve false si no existe el estudiante o la asignatura
    public boolean modificarNota(String nombreEstudiante, String nombreAsignatura, double nuevaNota) {
        Estudiante e = buscarEstudiante(nombreEstudiante);
        if (e == null) {
            return false;
        }
        return e.modificarNota(nombreAsignatura, nuevaNota);
    }

    //--------------------------------------------------------------
    // ESTADISTICAS
    //--------------------------------------------------------------

    public double calcularPromedioGeneral() {
        if (estudiantes.isEmpty()) {
            return 0;
        }

        double suma = 0;
        for (Estudiante e : estudiantes) {
            suma += e.getPromedio();
        }
        return suma / estudiantes.size();
    }

    public int contarAprobados() {
        int cantidad = 0;
        for (Estudiante e : estudiantes) {
            if (e.aprobo()) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public int contarReprobados() {
        return estudiantes.size() - contarAprobados();
    }

    public Estudiante buscarMayorPromedio() {
        if (estudiantes.isEmpty()) {
            return null;
        }

        Estudiante mayor = estudiantes.get(0);
        for (int i = 1; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getPromedio() > mayor.getPromedio()) {
                mayor = estudiantes.get(i);
            }
        }
        return mayor;
    }

    public Estudiante buscarMenorPromedio() {
        if (estudiantes.isEmpty()) {
            return null;
        }

        Estudiante menor = estudiantes.get(0);
        for (int i = 1; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getPromedio() < menor.getPromedio()) {
                menor = estudiantes.get(i);
            }
        }
        return menor;
    }

    // Texto de las estadisticas (sirve para pantalla y para el reporte)
    public String obtenerEstadisticas() {
        if (estudiantes.isEmpty()) {
            return "No hay estudiantes registrados." + System.lineSeparator();
        }

        String ln = System.lineSeparator();
        Estudiante mayor = buscarMayorPromedio();
        Estudiante menor = buscarMenorPromedio();

        StringBuilder sb = new StringBuilder();
        sb.append("Promedio general: ").append(Estudiante.formato(calcularPromedioGeneral())).append(ln);
        sb.append("Cantidad de aprobados: ").append(contarAprobados()).append(ln);
        sb.append("Cantidad de reprobados: ").append(contarReprobados()).append(ln);
        sb.append("Mayor promedio: ").append(mayor.getNombre())
          .append(" (").append(Estudiante.formato(mayor.getPromedio())).append(")").append(ln);
        sb.append("Menor promedio: ").append(menor.getNombre())
          .append(" (").append(Estudiante.formato(menor.getPromedio())).append(")").append(ln);
        return sb.toString();
    }

    //--------------------------------------------------------------
    // REPORTE EN ARCHIVO
    //--------------------------------------------------------------

    public boolean guardarReporte(String nombreArchivo) {
        if (!nombreArchivo.toLowerCase().endsWith(".txt")) {
            nombreArchivo = nombreArchivo + ".txt";
        }

        String ln = System.lineSeparator();
        StringBuilder sb = new StringBuilder();

        sb.append("REPORTE ACADEMICO").append(ln);
        sb.append("=================").append(ln).append(ln);

        sb.append("LISTADO DE ESTUDIANTES").append(ln);
        sb.append("----------------------").append(ln);
        for (Estudiante e : estudiantes) {
            sb.append(e.obtenerDetalle()).append(ln);
        }

        sb.append("ESTADISTICAS GENERALES").append(ln);
        sb.append("----------------------").append(ln);
        sb.append(obtenerEstadisticas());

        try (BufferedWriter escritor =
                     Files.newBufferedWriter(Paths.get(nombreArchivo), StandardCharsets.UTF_8)) {
            escritor.write(sb.toString());
            return true;
        } catch (IOException e) {
            System.out.println("No se pudo guardar el reporte: " + e.getMessage());
            return false;
        }
    }
}
    

