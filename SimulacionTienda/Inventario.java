/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimulacionTienda;

import java.util.ArrayList;

/**
 *
 * @author solan
 */
public class Inventario {
    private ArrayList<Producto> productos = new ArrayList<>();
 
    public void agregarProducto(Producto p) {
        productos.add(p);
    }
 
    public int cantidadProductos() {
        return productos.size();
    }
 
    public Producto getProducto(int indice) {
        return productos.get(indice);
    }
 
    public boolean hayStock(Producto p, int cantidad) {
        return p.hayStock(cantidad);
    }
 
    // Descuenta stock. Devuelve false si no habia suficiente.
    public boolean disminuirStock(Producto p, int cantidad) {
        if (!hayStock(p, cantidad)) {
            return false;
        }
        p.disminuirStock(cantidad);
        return true;
    }
 
    // Categorias sin repetir (Expansion 11)
    public ArrayList<String> getCategorias() {
        ArrayList<String> categorias = new ArrayList<>();
        for (Producto p : productos) {
            if (!categorias.contains(p.getCategoria())) {
                categorias.add(p.getCategoria());
            }
        }
        return categorias;
    }
 
    /**
     * Muestra el catalogo. Si categoria es null muestra todo; si no, filtra.
     * El numero mostrado es siempre la posicion real en el inventario.
     * Devuelve cuantos productos se mostraron.
     */
    public int mostrarProductos(String categoria) {
        int mostrados = 0;
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (categoria == null || p.getCategoria().equalsIgnoreCase(categoria)) {
                String detalle = p.getDetalle().isEmpty() ? "" : " | " + p.getDetalle();
                System.out.println((i + 1) + ". " + p.getNombre()
                    + " [" + p.getCategoria() + "]"
                    + " - $" + String.format("%,.0f", p.getPrecio())
                    + " (stock: " + p.getStock() + ")" + detalle);
                mostrados++;
            }
        }
        return mostrados;
    }
}