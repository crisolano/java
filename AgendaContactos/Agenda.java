/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AgendaContactos;

import java.io.BufferedReader; // leer
import java.io.BufferedWriter; // escribir
import java.io.IOException; // cosas de archivos
import java.nio.charset.StandardCharsets; // UTF-8 
import java.nio.file.Files;
import java.nio.file.Path; // rutas
import java.nio.file.Paths;
import java.util.ArrayList; 
/**
 *
 * @author solan
 */


public class Agenda {
    // Cantidad de digitos que debe tener el telefono (cambiar aqui si hace falta, ej. 9)
    private static final int LONGITUD_TELEFONO = 10;
    private static final String ARCHIVO = "contactos.txt";
    private static final String SEPARADOR = ";";

    private ArrayList<Contacto> contactos = new ArrayList<>();

    // Devuelve la posicion del contacto con ese nombre exacto, o -1 si no existe
    private int buscarIndice(String nombre) {
        for (int i = 0; i < contactos.size(); i++) {
            if (contactos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    private boolean telefonoValido(String telefono) {
        return telefono.matches("\\d{" + LONGITUD_TELEFONO + "}");
    }

    private boolean emailValido(String email) {
        return email.contains("@") && email.contains(".");
    }

    private boolean contieneSeparador(Contacto c) {
        return c.getNombre().contains(SEPARADOR)
                || c.getEmail().contains(SEPARADOR)
                || c.getGrupo().contains(SEPARADOR);
    }

    public boolean agregarContacto(Contacto c) {
        if (c.getNombre().isEmpty()) {
            System.out.println("El nombre es obligatorio.");
            return false;
        }

        if (!telefonoValido(c.getTelefono())) {
            System.out.println("El telefono debe tener solo numeros y exactamente "
                    + LONGITUD_TELEFONO + " digitos.");
            return false;
        }

        if (!emailValido(c.getEmail())) {
            System.out.println("El email debe contener un '@' y un '.'.");
            return false;
        }

        if (contieneSeparador(c)) {
            System.out.println("Los datos no pueden contener el caracter '" + SEPARADOR + "'.");
            return false;
        }

        // No se permite repetir nombre ni telefono
        for (Contacto existente : contactos) {
            if (existente.getNombre().equalsIgnoreCase(c.getNombre())
                    || existente.getTelefono().equals(c.getTelefono())) {
                System.out.println("Ya existe un contacto con ese nombre o telefono.");
                return false;
            }
        }

        contactos.add(c);
        System.out.println("Contacto agregado.");
        return true;
    }

    // Busqueda parcial: devuelve todos los contactos cuyo nombre contenga el texto
    public ArrayList<Contacto> buscarContacto(String texto) {
        ArrayList<Contacto> resultados = new ArrayList<>();
        String buscado = texto.toLowerCase();

        for (Contacto c : contactos) {
            if (c.getNombre().toLowerCase().contains(buscado)) {
                resultados.add(c);
            }
        }
        return resultados;
    }

    public void mostrarTodos() {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos para mostrar.");
            return;
        }

        for (Contacto c : contactos) {
            System.out.println("----------------------");
            c.mostrarInfo();
        }
        System.out.println("----------------------");
        System.out.println("Total: " + contactos.size());
    }

    public void mostrarContactosPorGrupo(String grupo) {
        int encontrados = 0;

        for (Contacto c : contactos) {
            if (c.getGrupo().equalsIgnoreCase(grupo)) {
                System.out.println("----------------------");
                c.mostrarInfo();
                encontrados++;
            }
        }

        if (encontrados == 0) {
            System.out.println("No hay contactos en el grupo '" + grupo + "'.");
        } else {
            System.out.println("----------------------");
            System.out.println("Total en el grupo: " + encontrados);
        }
    }

    public boolean eliminarContacto(String nombre) {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos en la agenda.");
            return false;
        }

        int i = buscarIndice(nombre);
        if (i == -1) {
            System.out.println("Contacto inexistente.");
            return false;
        }

        contactos.remove(i); // el ArrayList corre los elementos solo
        System.out.println("Contacto eliminado.");
        return true;
    }

    // Guarda un contacto por linea: nombre;telefono;email;grupo
    public boolean guardarEnArchivo() {
        try (BufferedWriter escritor =
                     Files.newBufferedWriter(Paths.get(ARCHIVO), StandardCharsets.UTF_8)) {
            for (Contacto c : contactos) {
                escritor.write(c.getNombre() + SEPARADOR + c.getTelefono() + SEPARADOR
                        + c.getEmail() + SEPARADOR + c.getGrupo());
                escritor.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("No se pudo guardar la agenda: " + e.getMessage());
            return false;
        }
    }

    // Carga los contactos del archivo. Devuelve cuantos contactos quedaron en la agenda.
    public int cargarDesdeArchivo() {
        Path ruta = Paths.get(ARCHIVO);

        if (!Files.exists(ruta)) {
            return 0; // primera ejecucion: todavia no hay archivo
        }

        ArrayList<Contacto> cargados = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length == 4) {
                    cargados.add(new Contacto(partes[0], partes[1], partes[2], partes[3]));
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo cargar la agenda: " + e.getMessage());
            return contactos.size();
        }

        contactos = cargados; // se reemplaza solo si la lectura salio bien
        return contactos.size();
    }
}