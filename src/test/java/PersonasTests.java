/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import Modelo.Estudiante;
import Modelo.Profesor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de integración para las clases Persona, Profesor y Estudiante.
 * @author juank
 */
public class PersonasTests {
     
    private Estudiante estudiante1;
    private Profesor profesor1;
        
    @BeforeEach
    public void setUp() {
        estudiante1 = new Estudiante(1010, "Laura Gómez", "Calle 10 #5-20", 300456789, 2005);
        profesor1 = new Profesor(2020, "Carlos Pérez", "Av. 3 #45-10", 301654321, 1980, "Matemáticas", 50000, 80);
    }

    @Test
    public void testCreacionEstudiante() {
        assertNotNull(estudiante1);
        assertEquals("Laura Gómez", estudiante1.getNombre());
        assertEquals(1010, estudiante1.getIdentificacion());
    }

    @Test
    public void testCreacionProfesor() {
        assertNotNull(profesor1);
        assertEquals("Carlos Pérez", profesor1.getNombre());
        assertEquals("Matemáticas", profesor1.getArea());
    }

    @Test
    public void testCalculoPagoMensualProfesor() {
        float esperado = (50000 * 80) + ((50000 * 80) * 0.20f); // 4.000.000 + 800.000 = 4.800.000
        assertEquals(esperado, profesor1.calcularPagoMensual(), 0.001);
    }

    @Test
    public void testCalculoPrestacionesProfesor() {
        float pagoMensual = profesor1.calcularPagoMensual();
        float esperadoPrestaciones = pagoMensual * 0.17f;
        assertEquals(esperadoPrestaciones, profesor1.calcularPrestaciones(), 0.001);
    }
}

