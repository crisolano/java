/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NotasCurva;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author solan
 */

public class Main {
    private static final double PROMEDIO_MINIMO = 6;
    private static final double NOTA_MAXIMA = 10;

    private static Scanner scanner = new Scanner(System.in);

    // ---------- Exp. 24: lectura segura con try-catch ----------

    private static double leerNota(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double nota = scanner.nextDouble();
                scanner.nextLine(); // limpia el salto de linea
                if (nota < 0 || nota > NOTA_MAXIMA) {
                    System.out.println("La nota debe estar entre 0 y " + NOTA_MAXIMA + ".");
                } else {
                    return nota;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida: debe ingresar un numero (use coma o punto segun su sistema).");
                scanner.nextLine(); // descarta el texto incorrecto
            }
        }
    }

    private static double leerPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = scanner.nextDouble();
                scanner.nextLine();
                if (valor > 0) {
                    return valor;
                }
                System.out.println("El valor debe ser mayor a 0.");
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida: debe ingresar un numero.");
                scanner.nextLine();
            }
        }
    }

    private static int leerEntero(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = scanner.nextInt();
                scanner.nextLine();
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Ingrese un numero entre " + min + " y " + max + ".");
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida: debe ingresar un numero entero.");
                scanner.nextLine();
            }
        }
    }

    private static String leerNombre(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }

    // ---------- Estadisticas ----------

    private static double promedioOriginal(Alumno[] alumnos) {
        double suma = 0;
        for (Alumno a : alumnos) {
            suma += a.getNotaOriginal();
        }
        return suma / alumnos.length;
    }

    private static double promedioFinal(Alumno[] alumnos) {
        double suma = 0;
        for (Alumno a : alumnos) {
            suma += a.getNotaFinal();
        }
        return suma / alumnos.length;
    }

    // Desviacion estandar poblacional de las notas finales
    private static double desviacionEstandar(Alumno[] alumnos) {
        double media = promedioFinal(alumnos);
        double sumaCuadrados = 0;
        for (Alumno a : alumnos) {
            sumaCuadrados += Math.pow(a.getNotaFinal() - media, 2);
        }
        return Math.sqrt(sumaCuadrados / alumnos.length);
    }

    // ---------- Curvas ----------

    private static void aplicarCurvaACurso(Alumno[] alumnos) {
        System.out.println("\nEl promedio es menor a " + PROMEDIO_MINIMO + ". Se aplicara una curva.");
        System.out.println("1. Puntos fijos (ej. +2)");
        System.out.println("2. Porcentual (ej. 10%)");
        System.out.println("3. Basada en el mejor alumno (10 - nota mas alta)");
        int tipo = leerEntero("Seleccione el tipo de curva: ", 1, 3);

        switch (tipo) {
            case 1: {
                double puntos = leerPositivo("Puntos a sumar: ");
                for (Alumno a : alumnos) {
                    a.aplicarCurva(puntos);
                }
                System.out.println("Curva aplicada: +" + puntos + " puntos.");
                break;
            }
            case 2: {
                double porcentaje = leerPositivo("Porcentaje a aumentar: ");
                for (Alumno a : alumnos) {
                    a.aplicarCurvaPorcentual(porcentaje);
                }
                System.out.println("Curva aplicada: +" + porcentaje + "%.");
                break;
            }
            default: {
                // Exp. 22: la curva es 10 - la nota original mas alta
                double mejor = 0;
                for (Alumno a : alumnos) {
                    if (a.getNotaOriginal() > mejor) {
                        mejor = a.getNotaOriginal();
                    }
                }
                double puntos = NOTA_MAXIMA - mejor;
                if (puntos <= 0) {
                    System.out.println("La nota mas alta ya es " + NOTA_MAXIMA + ", no hay curva que aplicar.");
                } else {
                    for (Alumno a : alumnos) {
                        a.aplicarCurva(puntos);
                    }
                    System.out.println("Nota mas alta: " + String.format("%.2f", mejor)
                        + " -> curva de +" + String.format("%.2f", puntos) + " puntos.");
                }
            }
        }
    }

    // ---------- Programa principal ----------

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE NOTAS CON CURVA ===");
        int n = leerEntero("Cantidad de alumnos: ", 1, 1000);
        Alumno[] alumnos = new Alumno[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Alumno " + (i + 1) + " ---");
            String nombre = leerNombre("Nombre: ");
            double p1 = leerNota("Parcial 1 (30%): ");
            double p2 = leerNota("Parcial 2 (30%): ");
            double ef = leerNota("Examen final (40%): ");
            alumnos[i] = new Alumno(nombre, p1, p2, ef);
        }

        double promedioInicial = promedioOriginal(alumnos);
        System.out.println("\nPromedio del curso (sin curva): " + String.format("%.2f", promedioInicial));

        boolean seAplicoCurva = promedioInicial < PROMEDIO_MINIMO;
        if (seAplicoCurva) {
            aplicarCurvaACurso(alumnos);
        } else {
            System.out.println("El promedio es suficiente, no se aplica curva.");
        }

        // Listado final
        System.out.println("\n===== LISTADO DE ALUMNOS =====");
        System.out.printf("%-15s %9s %7s  %s%n", "Nombre", "Original", "Final", "Estado");
        System.out.println("-----------------------------------------------");
        for (Alumno a : alumnos) {
            String estado = a.estaAprobado() ? "Aprobo" : "Reprobo";
            if (a.aprobadoGraciasALaCurva()) {
                estado += " (gracias a la curva)";
            }
            System.out.printf("%-15s %9.2f %7.2f  %s%n",
                a.getNombre(), a.getNotaOriginal(), a.getNotaFinal(), estado);
        }

        // Exp. 25: estadisticas avanzadas
        int pasaron = 0;
        for (Alumno a : alumnos) {
            if (a.aprobadoGraciasALaCurva()) {
                pasaron++;
            }
        }
        System.out.println("\n===== ESTADISTICAS =====");
        System.out.println("Promedio original:          " + String.format("%.2f", promedioInicial));
        System.out.println("Nueva media del curso:      " + String.format("%.2f", promedioFinal(alumnos)));
        System.out.println("Desviacion estandar (final): " + String.format("%.2f", desviacionEstandar(alumnos)));
        System.out.println("Pasaron de reprobado a aprobado por la curva: " + pasaron);

        scanner.close();
    }
}