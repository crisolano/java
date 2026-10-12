/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimulacionTienda;


/**
 *
 * @author solan
 */

public class Producto {
    private String nombre;
    private double precio;
    private int stock;
    private String categoria;

    public Producto(String pNombre, double pPrecio, int pStock, String pCategoria) {
        nombre = pNombre;
        precio = pPrecio;
        stock = pStock;
        categoria = pCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public String getCategoria() {
        return categoria;
    }

    // hay stock ?
    public boolean hayStock(int cantidad) {
        return cantidad > 0 && stock >= cantidad;
    }

    // disminuye el stock si se puede
    public void disminuirStock(int cantidad) {
        if (hayStock(cantidad)) {
            stock -= cantidad;
        }
    }

    // Detalle extra que cada clase hija puede sobrescribir
    public String getDetalle() {
        return "";
    }
}