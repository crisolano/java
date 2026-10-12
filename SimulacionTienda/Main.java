/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimulacionTienda;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author solan
 */

public class Main {
    Scanner scanner = new Scanner(System.in);
    Inventario inventario = new Inventario();
    ArrayList<Cliente> clientes = new ArrayList<>();
    Carrito carrito;

    public Main() {
        // Catalogo
        inventario.agregarProducto(new Producto("Camiseta", 25000, 10, "Ropa"));
        inventario.agregarProducto(new Producto("Pantalon", 50000, 20, "Ropa"));
        inventario.agregarProducto(new Producto("Zapatos", 100000, 5, "Calzado"));
        inventario.agregarProducto(new ProductoAlimenticio("Chocolatina", 3000, 50,
            "Alimentos", LocalDate.of(2027, 3, 15)));
        inventario.agregarProducto(new ProductoAlimenticio("Galletas", 4500, 30,
            "Alimentos", LocalDate.of(2027, 1, 20)));
        inventario.agregarProducto(new ProductoElectronico("Audifonos", 80000, 8,
            "Electronica", 12));
        inventario.agregarProducto(new ProductoElectronico("Cargador", 35000, 15,
            "Electronica", 6));

        // Un cliente ya registrado
        clientes.add(new Cliente("Cliente Demo", "demo@supertex.com"));
    }

    // ---------- Lectura segura de datos ----------

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    private String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }

    // ---------- Login (Expansion 14) ----------

    private void iniciarSesion() {
        System.out.println("==== TIENDA SUPERTEX =====");
        String email;
        while (true) {
            email = leerTexto("Ingrese su email para iniciar la compra: ");
            if (email.contains("@") && email.contains(".")) {
                break;
            }
            System.out.println("Email invalido.");
        }

        Cliente cliente = null;
        for (Cliente c : clientes) {
            if (c.getEmail().equalsIgnoreCase(email)) {
                cliente = c;
            }
        }
        if (cliente == null) {
            String nombre = leerTexto("Email nuevo. Ingrese su nombre para registrarse: ");
            cliente = new Cliente(nombre, email);
            clientes.add(cliente);
        }
        System.out.println("Bienvenido(a), " + cliente.getNombre() + "!");
        carrito = new Carrito(cliente, inventario);
    }

    // ---------- Menu ----------

    public void mostrarMenu() {
        iniciarSesion();
        int opcion;

        do {
            System.out.println("\n==== MENU =====");
            System.out.println("1. Ver productos");
            System.out.println("2. Filtrar productos por categoria");
            System.out.println("3. Comprar productos");
            System.out.println("4. Ver factura actual");
            System.out.println("5. Finalizar compra y salir\n");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    verProductos(null);
                    break;
                case 2:
                    filtrarPorCategoria();
                    break;
                case 3:
                    comprarProducto();
                    break;
                case 4:
                    carrito.mostrarFactura();
                    break;
                case 5:
                    carrito.mostrarFactura();
                    System.out.println("\nGracias por su compra.");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 5);
    }

    private void verProductos(String categoria) {
        System.out.println("\n--- PRODUCTOS" + (categoria == null ? "" : " (" + categoria + ")") + " ---");
        inventario.mostrarProductos(categoria);
    }

    private String elegirCategoria() {
        ArrayList<String> categorias = inventario.getCategorias();
        System.out.println("\n--- CATEGORIAS ---");
        for (int i = 0; i < categorias.size(); i++) {
            System.out.println((i + 1) + ". " + categorias.get(i));
        }
        System.out.println("0. Todas");
        int num = leerEntero("Seleccione categoria: ");
        if (num < 1 || num > categorias.size()) {
            return null; // 0 u otro valor = sin filtro
        }
        return categorias.get(num - 1);
    }

    private void filtrarPorCategoria() {
        verProductos(elegirCategoria());
    }

    private void comprarProducto() {
        // Antes de agregar, se puede filtrar el catalogo por categoria
        String categoria = elegirCategoria();
        verProductos(categoria);

        int num = leerEntero("Numero del producto (0 para cancelar): ");
        if (num == 0) {
            return;
        }
        if (num < 1 || num > inventario.cantidadProductos()) {
            System.out.println("Producto no existe.");
            return;
        }
        Producto elegido = inventario.getProducto(num - 1);
        if (categoria != null && !elegido.getCategoria().equalsIgnoreCase(categoria)) {
            System.out.println("Ese producto no pertenece a la categoria filtrada.");
            return;
        }

        int cantidad = leerEntero("Cantidad: ");
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a 0.");
        } else if (carrito.agregarProducto(elegido, cantidad)) {
            System.out.println("Producto agregado al carrito.");
        } else {
            System.out.println("No se pudo agregar: no hay stock suficiente o el carrito esta lleno.");
        }
    }

    public static void main(String[] args) {
        SimulacionTienda tienda = new SimulacionTienda();
        tienda.mostrarMenu();
        tienda.scanner.close();
    }
}