/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public abstract class Persona {
    protected String nombre;
    protected String telefono;
    protected Fecha fechaNacimiento;

    public Persona(String nombre, String telefono, Fecha fechaNacimiento) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract String getDescripcion(); 

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Teléfono: " + telefono + " | F. Nac: " + fechaNacimiento;
    }
}