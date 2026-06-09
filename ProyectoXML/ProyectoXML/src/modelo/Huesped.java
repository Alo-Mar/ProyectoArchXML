/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author 06alo
 */
/**
 * Clase modelo que representa un Huésped.
 * Contiene los atributos: ID, Nombre, Apellidos y Procedencia.
 */
public class Huesped {

    private int idHuesped;
    private String nombre;
    private String apellidos;
    private String procedencia;

    // Constructor vacío
    public Huesped() {
    }

    // Constructor con parámetros
    public Huesped(int idHuesped, String nombre, String apellidos, String procedencia) {
        this.idHuesped = idHuesped;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.procedencia = procedencia;
    }

    // Getters y Setters
    public int getIdHuesped() {
        return idHuesped;
    }

    public void setIdHuesped(int idHuesped) {
        this.idHuesped = idHuesped;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getProcedencia() {
        return procedencia;
    }

    public void setProcedencia(String procedencia) {
        this.procedencia = procedencia;
    }

    @Override
    public String toString() {
        return "ID: " + idHuesped
                + " | Nombre: " + nombre
                + " | Apellidos: " + apellidos
                + " | Procedencia: " + procedencia;
    }
}