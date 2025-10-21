/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Estudiante;
import Modelo.Fecha;
import Modelo.GestorReportes;
import Modelo.Persona;
import Modelo.Profesor;
import Vista.Vista;
import java.util.ArrayList;

/**
 *
 * @author user
 */
public class Controlador {

    public static void main(String[] args) {
        Vista vista = new Vista();
        ArrayList<Persona> personalColegio = new ArrayList<>();
        GestorReportes gestor = new GestorReportes(vista);

        personalColegio.add(new Estudiante("Laura Velez", "3111234567", new Fecha(10, 5, 2006), "Décimo"));
        personalColegio.add(new Estudiante("Mario Casas", "3217654321", new Fecha(25, 1, 2005), "Once"));
        
        Profesor prof1 = new Profesor("Javier Hernandez", "3001112233", new Fecha(1, 2, 1980), "CC 55555", "Física");
        prof1.registrarTrabajo(30000, 100);
        personalColegio.add(prof1);

        Profesor prof2 = new Profesor("Sofia Vergara", "3154443322", new Fecha(3, 4, 1992), "CC 66666", "Química");
        prof2.registrarTrabajo(28000, 120); 
        personalColegio.add(prof2);
        
        Profesor prof3 = new Profesor("Arturo Pérez", "3189998877", new Fecha(15, 9, 1975), "CC 77777", "Literatura");
        prof3.registrarTrabajo(25000, 110, "Cubre reemplazo");
        personalColegio.add(prof3);


        vista.mostrarMensaje(">>> INICIANDO SISTEMA DE GESTIÓN DEL COLEGIO <<<");
        vista.mostrarSeparador();

        gestor.generarReporteEstudiantes(personalColegio);
        gestor.generarReporteProfesores(personalColegio);
    }
}
