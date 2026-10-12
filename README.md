# Práctica Java: Programación Orientada a Objetos

Taller de práctica en Java con cinco ejercicios (Cajero Automático, Registro Académico, Tienda Online, Agenda de Contactos y Sistema de Notas con Curva) y 25 expansiones que los llevan de un programa simple a un diseño con varias clases, herencia, archivos y manejo de excepciones.

**Autor:** solan
**Entorno:** NetBeans / JDK 8 o superior (probado con Java 21)

---

## Contenido

| # | Ejercicio | Paquete | Expansiones | Temas principales |
|---|-----------|---------|-------------|-------------------|
| 1 | Cajero Automático | `CajeroAutom` | 1 a 5 | POO, condicionales, repetitivas, herencia |
| 2 | Registro Académico con Estadísticas | `ReporteAcademico` | 6 a 10 | Encapsulamiento, `ArrayList`, archivos |
| 3 | Simulación de Tienda Online | `SimulacionTienda` | 11 a 15 | Herencia, inventario, descuentos, clientes |
| 4 | Agenda de Contactos | `AgendaContactos` | 16 a 20 | `ArrayList`, validación, búsqueda parcial, archivos |
| 5 | Sistema de Notas con Curva | `NotasCurva` | 21 a 25 | Curvas, ponderaciones, excepciones, estadísticas |

> Los enunciados completos están en `PRACTICA 1 JAVA.pdf` (ejercicios base) y `Ejercicios 25 Practica JAVA.pdf` (expansiones).

---

## Estructura del proyecto

Cada paquete tiene una clase `Main` con el método `main` que inicia el programa.

```
Source Packages/
├── CajeroAutom/             (Ejercicio 1)
│   ├── Cuenta.java             (clase abstracta)
│   ├── CuentaBancaria.java
│   ├── CuentaAhorro.java
│   ├── CuentaCorriente.java
│   ├── Banco.java
│   └── Main.java
├── ReporteAcademico/        (Ejercicio 2)
│   ├── Asignatura.java
│   ├── Estudiante.java
│   ├── Curso.java
│   ├── GestionEstudiante.java
│   └── Main.java
├── SimulacionTienda/        (Ejercicio 3)
│   ├── Producto.java
│   ├── ProductoAlimenticio.java
│   ├── ProductoElectronico.java
│   ├── Inventario.java
│   ├── Cliente.java
│   ├── Carrito.java
│   └── Main.java
├── AgendaContactos/         (Ejercicio 4)
│   ├── Contacto.java
│   ├── Agenda.java
│   └── Main.java
└── NotasCurva/              (Ejercicio 5)
    ├── Alumno.java
    └── Main.java
```

---

## Cómo ejecutar

### Desde NetBeans
1. Abre el proyecto y entra al paquete del ejercicio.
2. Clic derecho sobre `Main.java`, **Run File** (`Shift + F6`).

### Desde la terminal
Desde la carpeta de los paquetes (`src`), compila el paquete y ejecuta su `Main`:

```bash
javac -d out CajeroAutom/*.java
java -cp out CajeroAutom.Main

javac -d out ReporteAcademico/*.java
java -cp out ReporteAcademico.Main

javac -d out SimulacionTienda/*.java
java -cp out SimulacionTienda.Main

javac -d out AgendaContactos/*.java
java -cp out AgendaContactos.Main

javac -d out NotasCurva/*.java
java -cp out NotasCurva.Main
```

> En el ejercicio 4, el archivo `contactos.txt` se crea en la carpeta desde donde ejecutes el programa. En el ejercicio 2, el reporte `.txt` se guarda en la misma ubicación.

---

## Ejercicio 1: Cajero Automático (`CajeroAutom`)

Simula un cajero con una clase `CuentaBancaria` (atributos privados `titular`, `saldo` y `pin`; métodos `depositar()`, `retirar()` y `consultarSaldo()`).

- El usuario tiene **máximo 3 intentos** de PIN; si falla, la cuenta queda bloqueada.
- Menú en un `while`: consultar saldo, retirar (sin pasarse del saldo), depositar y salir.

**Expansiones 1 a 5**

| Expansión | Descripción |
|-----------|-------------|
| 1. Transferencias | `transferir(CuentaBancaria destino, double monto)` validando el saldo |
| 2. Historial | `ArrayList<String>` con las últimas 5 transacciones y opción "Consultar Movimientos" |
| 3. Múltiples cuentas | El `main` maneja varias cuentas; se pide titular antes del PIN |
| 4. Clase `Banco` | Contiene las cuentas, con `buscarCuenta(titular)` y `validarPin(titular, pin)` |
| 5. Herencia | Clase abstracta `Cuenta`; `CuentaAhorro` (interés al depositar) y `CuentaCorriente` (límite de sobregiro) |

---

## Ejercicio 2: Registro Académico con Estadísticas (`ReporteAcademico`)

Clase `Estudiante` con `calcularPromedio()` y `aprobo()` (promedio ≥ 6). Se piden N estudiantes y se muestra el promedio general, aprobados/reprobados y el mejor y peor promedio.

**Clases:** `Asignatura` (nombre y nota final), `Estudiante`, `Curso` (lista de estudiantes y estadísticas) y `GestionEstudiante`.

**Expansiones 6 a 10**

| Expansión | Descripción |
|-----------|-------------|
| 6. Asignaturas múltiples | `Estudiante` tiene un `ArrayList<Asignatura>`; el promedio es el de todas sus asignaturas |
| 7. Clase `Curso` | Promedio general, aprobados y mejor/peor estudiante dentro de `Curso` |
| 8. Asistencia | Aprueba solo con promedio ≥ 6 **y** faltas < 10 |
| 9. Reporte en archivo | `guardarReporte(String nombreArchivo)` genera un `.txt` con alumnos, promedios y estadísticas |
| 10. Búsqueda y modificación | `buscarEstudiante(nombre)` y `modificarNota(estudiante, asignatura, nuevaNota)` |

---

## Ejercicio 3: Simulación de Tienda Online (`SimulacionTienda`)

Tienda por consola con catálogo, carrito de compras, menú y factura final.

**Clases**

| Clase | Responsabilidad |
|-------|-----------------|
| `Producto` | Nombre, precio, stock y categoría. `hayStock()` y `disminuirStock()` |
| `ProductoAlimenticio` | Hereda de `Producto`; agrega `fechaCaducidad` |
| `ProductoElectronico` | Hereda de `Producto`; agrega `mesesGarantia` |
| `Inventario` | Guarda el catálogo en un `ArrayList<Producto>` y controla el stock |
| `Cliente` | Nombre y email |
| `Carrito` | Agrega productos, valida stock vía `Inventario` y calcula subtotal, descuento y total |
| `Main` | Login por email y menú |

**Expansiones 11 a 15**
- **11. Categorías:** filtrar el catálogo por categoría antes de comprar.
- **12. Descuentos:** 10% si el subtotal supera $100.000 (constantes `UMBRAL_DESCUENTO` y `PORCENTAJE_DESCUENTO` en `Carrito`). La factura muestra subtotal, descuento y total.
- **13. Herencia:** productos alimenticios y electrónicos.
- **14. Clientes:** "login" por email; si no existe, se registra con su nombre.
- **15. Inventario centralizado:** el carrito nunca toca el stock del producto directamente.

**Menú:** ver productos, filtrar por categoría, comprar, ver factura y finalizar (muestra la factura final).

---

## Ejercicio 4: Agenda de Contactos (`AgendaContactos`)

Agenda por consola con las clases `Contacto` (nombre, teléfono, email, grupo) y `Agenda`, más un `Main` con el menú para registrar, buscar, listar y eliminar contactos.

**Expansiones 16 a 20**
- **16. `ArrayList`:** sin límite de 20 contactos.
- **17. Validación:** el teléfono debe tener solo números y exactamente 10 dígitos (constante `LONGITUD_TELEFONO`); el email debe contener `@` y `.`. No se permiten nombres ni teléfonos repetidos.
- **18. Búsqueda parcial:** `buscarContacto()` devuelve una lista con todos los nombres que contengan el texto, sin distinguir mayúsculas.
- **19. Grupos:** atributo `grupo` y `mostrarContactosPorGrupo()`.
- **20. Persistencia:** `guardarEnArchivo()` y `cargarDesdeArchivo()` con un archivo de texto `contactos.txt`, un contacto por línea:
  ```
  nombre;telefono;email;grupo
  ```
  Usa `java.nio.file` (`Files`, `Path`, `Paths`), `BufferedReader`/`BufferedWriter` y UTF-8. La carga reemplaza la lista solo si la lectura termina bien.

---

## Ejercicio 5: Sistema de Notas con Curva (`NotasCurva`)

Calcula las notas de un curso y aplica una curva si el promedio es menor a 6.

**Clases:** `Alumno` (nota original calculada, nota final, estado) y `Main`.

**Expansiones 21 a 25**
- **21. Curva porcentual:** `aplicarCurvaPorcentual(double)`, sin pasar de 10.
- **22. Curva del mejor alumno:** la curva es `10 - nota más alta` para todos.
- **23. Ponderaciones:** parcial 1 (30%), parcial 2 (30%) y examen final (40%) con `calcularNotaOriginal()`. La curva se aplica sobre esa nota.
- **24. Excepciones:** `try-catch` de `InputMismatchException` al pedir las notas; vuelve a preguntar si se escribe texto.
- **25. Estadísticas:** nueva media, desviación estándar poblacional de las notas finales y cuántos alumnos pasaron de reprobado a aprobado gracias a la curva.

Si el promedio es menor a 6, el programa permite elegir el tipo de curva: puntos fijos, porcentual o basada en el mejor alumno.

> `Scanner.nextDouble()` depende de la configuración regional. Si tu sistema usa coma decimal, escribe `7,5` en lugar de `7.5`.

---

## Conceptos practicados

- **Encapsulamiento:** atributos `private` con getters.
- **Herencia y polimorfismo:** `Cuenta`, `Producto` y sus clases hijas, con `@Override`.
- **Clases abstractas:** `Cuenta` como base de los tipos de cuenta.
- **Colecciones:** arreglos y `ArrayList`.
- **Control de flujo:** `while`, `do-while`, `switch` e `if`.
- **Validación de datos:** rangos, expresiones regulares y formatos.
- **Manejo de excepciones:** `InputMismatchException`, `IOException` y `IllegalArgumentException`.
- **Archivos:** lectura y escritura de texto con `java.nio.file`.
- **Diseño de clases:** cada clase con una responsabilidad (`Inventario`, `Banco`, `Curso`, `GestionEstudiante`).