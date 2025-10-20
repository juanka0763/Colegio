/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import Modelo.Estudiante;

/**
 *
 * @author juank
 */
public class EstudianteTest {

    private Estudiante estudiante;

    @BeforeEach
    public void setUp() {
        estudiante = new Estudiante(1010, "Laura Gómez", "Calle 10 #5-20", 300456789, 2005);
    }

    @Test
    public void testCreacionEstudiante() {
        assertNotNull(estudiante);
        assertEquals(1010, estudiante.getIdentificacion());
        assertEquals("Laura Gómez", estudiante.getNombre());
        assertEquals("Calle 10 #5-20", estudiante.getDireccion());
        assertEquals(300456789, estudiante.getTelefono());
        assertEquals(2005, estudiante.getNacimiento());
    }

    @Test
    public void testToStringDebeContenerNombreYEtiqueta() {
        String texto = estudiante.toString();
        assertTrue(texto.contains("=== Estudiante ==="));
        assertTrue(texto.contains("Laura Gómez"));
        assertTrue(texto.contains("Identificación: 1010"));
    }
}