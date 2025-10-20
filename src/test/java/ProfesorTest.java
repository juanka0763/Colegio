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
import Modelo.Profesor;
/**
 *
 * @author juank
 */
public class ProfesorTest {

    private Profesor profesor;

    @BeforeEach
    public void setUp() {
        profesor = new Profesor(
            2020,
            "Carlos Pérez",
            "Av. 3 #45-10",
            301654321,
            1980,
            "Matemáticas",
            50000f,
            80
        );
    }

    @Test
    public void testCreacionProfesor() {
        assertNotNull(profesor);
        assertEquals(2020, profesor.getIdentificacion());
        assertEquals("Carlos Pérez", profesor.getNombre());
        assertEquals("Matemáticas", profesor.getArea());
        assertEquals(50000f, profesor.getSalarioPorHora());
        assertEquals(80, profesor.getHorasTrabajo());
    }

    @Test
    public void testCalculoPagoMensual() {
        // pagoBase = 50000 * 80 = 4,000,000
        // pagoTotal = pagoBase + 20% = 4,800,000
        float esperado = 4800000f;
        assertEquals(esperado, profesor.calcularPagoMensual(), 0.001f);
    }

    @Test
    public void testCalculoPrestaciones() {
        // 17% de 4,800,000 = 816,000
        float esperadoPrestaciones = 816000f;
        assertEquals(esperadoPrestaciones, profesor.calcularPrestaciones(), 0.001f);
    }

    @Test
    public void testToStringDebeContenerDatosImportantes() {
        String texto = profesor.toString();
        assertTrue(texto.contains("=== Profesor ==="));
        assertTrue(texto.contains("Carlos Pérez"));
        assertTrue(texto.contains("Matemáticas"));
        assertTrue(texto.contains("Pago mensual"));
        assertTrue(texto.contains("Prestaciones sociales"));
    }

    @Test
    public void testSettersYGetters() {
        profesor.setArea("Física");
        profesor.setSalarioPorHora(60000f);
        profesor.setHorasTrabajo(70);

        assertEquals("Física", profesor.getArea());
        assertEquals(60000f, profesor.getSalarioPorHora());
        assertEquals(70, profesor.getHorasTrabajo());
    }
}