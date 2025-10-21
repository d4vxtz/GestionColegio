/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.Locale; 
/**
 *
 * @author user
 */
public class Profesor extends Persona {
    private String cedula;
    private String area;
    private double salarioPorHora;
    private int horasTrabajadas;

    public Profesor(String nombre, String telefono, Fecha fechaNacimiento, String cedula, String area) {
        super(nombre, telefono, fechaNacimiento);
        this.cedula = cedula;
        this.area = area;
        this.salarioPorHora = 0;
        this.horasTrabajadas = 0;
    }

    public double getSalarioTotal() {
        double salarioBase = this.salarioPorHora * this.horasTrabajadas;
        double bonificacion = salarioBase * 0.20;
        return salarioBase + bonificacion;
    }

    public double getPrestaciones() {
        return getSalarioTotal() * 0.17;
    }
    
    public void registrarTrabajo(double salarioHora, int horas) {
        this.salarioPorHora = salarioHora;
        this.horasTrabajadas = horas;
    }

    public void registrarTrabajo(double salarioHora, int horas, String observacion) {
        this.salarioPorHora = salarioHora;
        this.horasTrabajadas = horas;
        System.out.println("LOG: Registro de horas para " + this.getNombre() + " con observación: " + observacion);
    }
    
    @Override
    public String getDescripcion() {
        return "Profesor del área de: " + area;
    }

    @Override
    public String toString() {
        return "[PROFESOR] " + super.toString() + " | Área: " + area + 
               String.format(Locale.US, " | Salario Total: $%.2f", getSalarioTotal());
    }
}