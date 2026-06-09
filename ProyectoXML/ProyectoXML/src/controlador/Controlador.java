/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author 06alo
 */


import archivo.ArchivoXML;
import modelo.Huesped;
import java.util.List;

/**
 * Controlador del patrón MVC.
 * Actúa como intermediario entre la Vista y el Modelo/ArchivoXML.
 */
public class Controlador {

    private ArchivoXML archivoXML;

    public Controlador() {
        this.archivoXML = new ArchivoXML();
    }

    /**
     * Registra un nuevo huésped en el archivo XML.
     *
     * @param id          ID del huésped (como String, se convierte a int).
     * @param nombre      Nombre del huésped.
     * @param apellidos   Apellidos del huésped.
     * @param procedencia Ciudad / estado de procedencia.
     * @throws Exception  Si algún campo está vacío o el ID no es numérico.
     */
    public void registrarHuesped(String id, String nombre, String apellidos, String procedencia)
            throws Exception {

        // Validaciones básicas
        if (id.trim().isEmpty() || nombre.trim().isEmpty()
                || apellidos.trim().isEmpty() || procedencia.trim().isEmpty()) {
            throw new Exception("Todos los campos son obligatorios.");
        }

        int idInt;
        try {
            idInt = Integer.parseInt(id.trim());
        } catch (NumberFormatException e) {
            throw new Exception("El ID debe ser un número entero.");
        }

        Huesped huesped = new Huesped(idInt, nombre.trim(), apellidos.trim(), procedencia.trim());
        archivoXML.agregarHuesped(huesped);
    }

    /**
     * Obtiene la lista de todos los huéspedes del archivo XML.
     *
     * @return Lista de Huésped.
     * @throws Exception Si ocurre un error al leer el archivo.
     */
    public List<Huesped> listarHuespedes() throws Exception {
        return archivoXML.leerXML();
    }
}