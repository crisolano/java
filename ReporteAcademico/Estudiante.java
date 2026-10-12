/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ReporteAcademico;

import java.util.ArrayList;
import java.util.Locale;

/**
 *
 * @author solan
 */

public class Estudiante {
    private static final double PROMEDIO_MINIMO = 6;
    private static final int LIMITE_FALTAS = 10; // con 10 faltas o mas reprueba

    private String nombre;
    private ArrayList<Asignatura> asignaturas = new ArrayList<>();
    private int faltas;
    private double promedio;

    public Estudiante(String pNombre, int pFaltas) {
        nombre = pNombre;
        faltas = pFaltas;
        promedio = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getFaltas() {
        return faltas;
    }

    public double getPromedio() {
        return promedio;
    }

    // Devuelve la asignatura con ese nombre, o null si el estudiante no la tiene
    public Asignatura buscarAsignatura(String nombreAsignatura) {
        for (Asignatura a : asignaturas) {
            if (a.getNombre().equalsIgnoreCase(nombreAsignatura)) {
                return a;
            }
        }
        return null;
    }

    // No permite repetir la misma asignatura
    public boolean agregarAsignatura(Asignatura a) {
        if (buscarAsignatura(a.getNombre()) != null) {
            return false;
        }
        asignaturas.add(a);
        calcularPromedio();
        return true;
    }

    public boolean modificarNota(String nombreAsignatura, double nuevaNota) {
        Asignatura a = buscarAsignatura(nombreAsignatura);
        if (a == null) {
            return false;
        }
        a.setNotaFinal(nuevaNota);
        calcularPromedio(); // el promedio se actualiza con la nota nueva
        return true;
    }

    public void calcularPromedio() {
        if (asignaturas.isEmpty()) {
            promedio = 0;
            return;
        }

        double suma = 0;
        for (Asignatura a : asignaturas) {
            suma += a.getNotaFinal();
        }
        promedio = suma / asignaturas.size();
    }

    // Aprueba solo si el promedio es suficiente Y no tiene demasiadas faltas
    public boolean aprobo() {
        return promedio >= PROMEDIO_MINIMO && faltas < LIMITE_FALTAS;
    }

    public String getEstado() {
        if (aprobo()) {
            return "Aprobo";
        }
        if (promedio >= PROMEDIO_MINIMO) {
            return "Reprobo por inasistencia";
        }
        return "Reprobo";
    }

    public static String formato(double valor) {
        return String.format(Locale.US, "%.2f", valor);
    }

    // Texto con todos los datos del estudiante (sirve para pantalla y para el reporte)
    public String obtenerDetalle() {
        String ln = System.lineSeparator();
        StringBuilder sb = new StringBuilder();

        sb.append(nombre).append(" - ").append(getEstado()).append(ln);
        sb.append("  Promedio: ").append(formato(promedio))
          .append(" | Faltas: ").append(faltas).append(ln);

        for (Asignatura a : asignaturas) {
            sb.append("  - ").append(a.getNombre()).append(": ")
              .append(formato(a.getNotaFinal())).append(ln);
        }
        return sb.toString();
    }

    public void mostrarInfo() {
        System.out.print(obtenerDetalle());
    }
}
