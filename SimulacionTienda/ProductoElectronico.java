/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimulacionTienda;

/**
 *
 * @author solan
 */
public class ProductoElectronico extends Producto {
    private int mesesGarantia;
 
    public ProductoElectronico(String pNombre, double pPrecio, int pStock,
                               String pCategoria, int pMesesGarantia) {
        super(pNombre, pPrecio, pStock, pCategoria);
        mesesGarantia = pMesesGarantia;
    }
 
    public int getMesesGarantia() {
        return mesesGarantia;
    }
 
    @Override
    public String getDetalle() {
        return "garantia: " + mesesGarantia + " meses";
    }
}
 