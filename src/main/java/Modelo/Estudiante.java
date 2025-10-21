/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class Estudiante extends Persona {
    private String curso; 

    public Estudiante(String nombre, String telefono, Fecha fechaNacimiento, String curso) {
        super(nombre, telefono, fechaNacimiento);
        this.curso = curso;
    }

    @Override
    public String getDescripcion() {
        return "Estudiante del curso: " + curso;
    }

    @Override
    public String toString() {
        return "[ESTUDIANTE] " + super.toString() + " | Curso: " + curso;
    }
}