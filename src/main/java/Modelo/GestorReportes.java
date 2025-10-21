/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import Vista.Vista;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 *
 * @author user
 */
public class GestorReportes {
    private Vista vista;

    public GestorReportes(Vista vista) {
        this.vista = vista;
    }

    public void generarReporteEstudiantes(ArrayList<Persona> personas) {
        vista.mostrarMensaje("--- REPORTE DE ESTUDIANTES ---");
        for (Persona p : personas) {
            if (p instanceof Estudiante) {
                vista.mostrarMensaje(p.toString());
            }
        }
        vista.mostrarSeparador();
    }

    public void generarReporteProfesores(ArrayList<Persona> personas) {
        vista.mostrarMensaje("---REPORTE DE PROFESORES (Ordenado por Salario) ---");

        ArrayList<Profesor> profesores = personas.stream()
                .filter(p -> p instanceof Profesor)
                .map(p -> (Profesor) p)          
                .sorted(Comparator.comparingDouble(Profesor::getSalarioTotal)) 
                .collect(Collectors.toCollection(ArrayList::new));
        
        double totalPrestaciones = 0;
        for (Profesor prof : profesores) {
            vista.mostrarMensaje(prof.toString());
            totalPrestaciones += prof.getPrestaciones();
        }

        vista.mostrarMensaje("------------------------------------------");
        vista.mostrarMensaje(String.format("TOTAL PRESTACIONES SOCIALES A CUBRIR: $%.2f", totalPrestaciones));
        vista.mostrarSeparador();
    }
}
