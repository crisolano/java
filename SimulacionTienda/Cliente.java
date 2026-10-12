/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SimulacionTienda;

/**
 *
 * @author solan
 */
public class Cliente {
    private String nombre;
    private String email;
 
    public Cliente(String pNombre, String pEmail) {
        nombre = pNombre;
        email = pEmail;
    }
 
    public String getNombre() {
        return nombre;
    }
 
    public String getEmail() {
        return email;
    }
}
 