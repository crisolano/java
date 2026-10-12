/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NotasCurva;

/**
 *
 * @author solan
 */

public class Alumno {
    private static final double NOTA_MAXIMA = 10;
    private static final double NOTA_MINIMA_APROBAR = 6;

    private static final double PESO_PARCIAL1 = 0.30;
    private static final double PESO_PARCIAL2 = 0.30;
    private static final double PESO_EXAMEN = 0.40;

    private String nombre;
    private double notaParcial1;
    private double notaParcial2;
    private double examenFinal;
    private double notaOriginal; // resultado de aplicar las ponderaciones
    private double notaFinal;    // notaOriginal + curva

    public Alumno(String nombre, double pNotaParcial1, double pNotaParcial2, double pExamenFinal) {
        validarNota(notaParcial1);
        validarNota(notaParcial2);
        validarNota(examenFinal);
        this.nombre = nombre;
        this.notaParcial1 = pNotaParcial1;
        this.notaParcial2 = pNotaParcial2;
        this.examenFinal = pExamenFinal;
        this.notaOriginal = calcularNotaOriginal();
        this.notaFinal = notaOriginal;
    }

    private static void validarNota(double nota) {
        if (nota < 0 || nota > NOTA_MAXIMA) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y " + NOTA_MAXIMA);
        }
    }

    // Exp. 23: nota original = 30% parcial1 + 30% parcial2 + 40% examen final
    public double calcularNotaOriginal() {
        double nota = notaParcial1 * PESO_PARCIAL1
                    + notaParcial2 * PESO_PARCIAL2
                    + examenFinal * PESO_EXAMEN;
        return Math.round(nota * 100.0) / 100.0; // 2 decimales
    }

    public String getNombre() {
        return nombre;
    }

    public double getNotaParcial1() {
        return notaParcial1;
    }

    public double getNotaParcial2() {
        return notaParcial2;
    }

    public double getExamenFinal() {
        return examenFinal;
    }

    public double getNotaOriginal() {
        return notaOriginal;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    // Curva en puntos fijos (acepta decimales, p. ej. +1.5 para la curva del mejor alumno)
    public boolean aplicarCurva(double puntos) {
        if (puntos <= 0) {
            return false;
        }
        notaFinal = Math.min(NOTA_MAXIMA, notaFinal + puntos);
        return true;
    }

    // Exp. 21: curva porcentual (10% de 5.0 es +0.5), sin pasar de 10
    public boolean aplicarCurvaPorcentual(double porcentaje) {
        if (porcentaje <= 0) {
            return false;
        }
        double incremento = notaFinal * porcentaje / 100.0;
        notaFinal = Math.min(NOTA_MAXIMA, notaFinal + incremento);
        return true;
    }

    // Aprueba con nota final >= 6 (ya incluye la curva)
    public boolean estaAprobado() {
        return notaFinal >= NOTA_MINIMA_APROBAR;
    }

    // Exp. 25: saber si habria aprobado sin curva
    public boolean aprobabaSinCurva() {
        return notaOriginal >= NOTA_MINIMA_APROBAR;
    }

    public boolean aprobadoGraciasALaCurva() {
        return !aprobabaSinCurva() && estaAprobado();
    }

    public void mostrarInfo() {
        System.out.println("Alumno:        " + nombre);
        System.out.println("Parcial 1:     " + notaParcial1 + " (30%)");
        System.out.println("Parcial 2:     " + notaParcial2 + " (30%)");
        System.out.println("Examen final:  " + examenFinal + " (40%)");
        System.out.println("Nota original: " + String.format("%.2f", notaOriginal));
        System.out.println("Nota final:    " + String.format("%.2f", notaFinal));
        System.out.println("Estado:        " + (estaAprobado() ? "Aprobado" : "Reprobado"));
    }
}