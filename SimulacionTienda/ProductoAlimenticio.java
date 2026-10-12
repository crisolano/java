/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimulacionTienda;

import java.time.LocalDate;

/**
 *
 * @author solan
 */
public class ProductoAlimenticio extends Producto {
    private final LocalDate fechaCaducidad;
 
    public ProductoAlimenticio(String pNombre, double pPrecio, int pStock,
                               String pCategoria, LocalDate pFechaCaducidad) {
        super(pNombre, pPrecio, pStock, pCategoria);
        fechaCaducidad = pFechaCaducidad;
    }
 
    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }
 
    @Override
    public String getDetalle() {
        return "vence: " + fechaCaducidad;
    }
}
 
