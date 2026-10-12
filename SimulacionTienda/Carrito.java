/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimulacionTienda;

/**
 *
 * @author solan
 */
public class Carrito {
    // Descuento: 10% si el subtotal supera este monto
    public static final double UMBRAL_DESCUENTO = 100000;
    public static final double PORCENTAJE_DESCUENTO = 0.10;
 
    private Cliente cliente;
    private Inventario inventario;
    private Producto[] productos = new Producto[50];
    private int[] cantidades = new int[50];
    private int total = 0; // cantidad de lineas en el carrito
 
    public Carrito(Cliente pCliente, Inventario pInventario) {
        cliente = pCliente;
        inventario = pInventario;
    }
 
    public Cliente getCliente() {
        return cliente;
    }
 
    public boolean estaVacio() {
        return total == 0;
    }
 
    public boolean agregarProducto(Producto p, int cantidad) {
        // Si el producto ya esta en el carrito, se suma a la misma linea
        int linea = buscarLinea(p);
 
        if (linea == -1 && total >= productos.length) {
            return false; // carrito lleno
        }
        if (!inventario.disminuirStock(p, cantidad)) {
            return false; // no hay stock suficiente
        }
        if (linea == -1) {
            productos[total] = p;
            cantidades[total] = cantidad;
            total++;
        } else {
            cantidades[linea] += cantidad;
        }
        return true;
    }
 
    private int buscarLinea(Producto p) {
        for (int i = 0; i < total; i++) {
            if (productos[i] == p) {
                return i;
            }
        }
        return -1;
    }
 
    public double calcularSubtotal() {
        double suma = 0;
        for (int i = 0; i < total; i++) {
            suma += productos[i].getPrecio() * cantidades[i];
        }
        return suma;
    }
 
    public double calcularDescuento() {
        double subtotal = calcularSubtotal();
        if (subtotal > UMBRAL_DESCUENTO) {
            return subtotal * PORCENTAJE_DESCUENTO;
        }
        return 0;
    }
 
    public double calcularTotal() {
        return calcularSubtotal() - calcularDescuento();
    }
 
    public void mostrarFactura() {
        System.out.println("\n===== FACTURA =====");
        System.out.println("Cliente: " + cliente.getNombre() + " (" + cliente.getEmail() + ")");
        System.out.println("-------------------");
        if (total == 0) {
            System.out.println("El carrito esta vacio.");
        }
        for (int i = 0; i < total; i++) {
            double subtotalLinea = productos[i].getPrecio() * cantidades[i];
            System.out.println(productos[i].getNombre()
                + " x" + cantidades[i]
                + " = $" + String.format("%,.0f", subtotalLinea));
        }
        System.out.println("-------------------");
        System.out.println("Subtotal:  $" + String.format("%,.0f", calcularSubtotal()));
        double descuento = calcularDescuento();
        if (descuento > 0) {
            System.out.println("Descuento (" + (int) (PORCENTAJE_DESCUENTO * 100)
                + "%): -$" + String.format("%,.0f", descuento));
        } else {
            System.out.println("Descuento: $0 (aplica en compras mayores a $"
                + String.format("%,.0f", UMBRAL_DESCUENTO) + ")");
        }
        System.out.println("TOTAL A PAGAR: $" + String.format("%,.0f", calcularTotal()));
    }
}