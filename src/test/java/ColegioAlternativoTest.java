/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import Modelo.Estudiante;
import Modelo.Fecha;
import Modelo.Persona;
import Modelo.Profesor;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
/**
 *
 * @author user
 */
public class ColegioAlternativoTest {

    private Profesor profesorTest;
    private Estudiante estudianteTest;

    @BeforeEach
    public void setUp() {
        Fecha fecha = new Fecha(1, 1, 1990);
        profesorTest = new Profesor("Profesor de Prueba", "12345", fecha, "T-123", "Testing");
        estudianteTest = new Estudiante("Estudiante de Prueba", "54321", new Fecha(5, 5, 2005), "Pruebas Automatizadas I");
    }


    @Test
    public void testProfesorSinHorasRegistradas() {
        assertEquals(0.0, profesorTest.getSalarioTotal(), "El salario inicial debe ser 0");
        assertEquals(0.0, profesorTest.getPrestaciones(), "Las prestaciones iniciales deben ser 0");
    }

    @Test
    public void testCalculoSalarioDespuesDeRegistro() {
        profesorTest.registrarTrabajo(50000, 40);
        assertEquals(2400000.0, profesorTest.getSalarioTotal(), 0.01);
        assertEquals(408000.0, profesorTest.getPrestaciones(), 0.01);
    }
    
    @Test
    public void testGetDescripcionPolimorfico() {
        assertTrue(profesorTest.getDescripcion().contains("Profesor del área de: Testing"));
        assertTrue(estudianteTest.getDescripcion().contains("Estudiante del curso: Pruebas Automatizadas I"));
    }

    // --- PRUEBA DE INTEGRACIÓN ---

    @Test
    public void testListaHeterogeneaYPolimorfismo() {
        ArrayList<Persona> personal = new ArrayList<>();
        personal.add(profesorTest);
        personal.add(estudianteTest);

        String infoProfesor = personal.get(0).toString();
        String infoEstudiante = personal.get(1).toString();

        assertTrue(infoProfesor.startsWith("[PROFESOR]"), "El toString de Profesor debe tener el prefijo correcto.");
        assertTrue(infoEstudiante.startsWith("[ESTUDIANTE]"), "El toString de Estudiante debe tener el prefijo correcto.");
        
        // Esta línea ahora pasará porque el toString generará "$0.00" con punto.
        assertTrue(infoProfesor.contains("Salario Total: $0.00"), "El salario en el toString debe reflejar el estado actual del objeto.");
    }
}