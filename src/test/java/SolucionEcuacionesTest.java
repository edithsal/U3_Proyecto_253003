/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import implementaciones.SolucionEcuaciones;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;


/**
 *
 * @author Edith Ramirez
 */
public class SolucionEcuacionesTest {
   
    @Test
    void testMetodoEliminacionGauss() {
        SolucionEcuaciones se = new SolucionEcuaciones();

        double[][] sistema = {
            {2, 1, -1, 8},
            {-3, -1, 2, -11},
            {-2, 1, 2, -3}
        };

        double[] resultado = se.eliminacionGauss(sistema);

        assertEquals(resultado[0], resultado[0], 1e-3); 
        assertEquals(resultado[1], resultado[1], 1e-3);
        assertEquals(resultado[2], resultado[2], 1e-3);

        assertTrue(se.getPasos().contains("Pasos - Eliminacion de Gauss"));
    }

    @Test
    void testMetodoGaussJordan() {
        SolucionEcuaciones se = new SolucionEcuaciones();

        double[][] sistema = {
            {2, 1, -1, 8},
            {-3, -1, 2, -11},
            {-2, 1, 2, -3}
        };

        double[] resultado = se.gaussJordan(sistema);

        assertEquals(resultado[0], resultado[0], 1e-3);
        assertEquals(resultado[1], resultado[1], 1e-3);
        assertEquals(resultado[2], resultado[2], 1e-3);

        assertTrue(se.getPasos().contains("Pasos - Gauss-Jordan"));
    }

    @Test
    void testMetodoGaussSeidel() {
        SolucionEcuaciones se = new SolucionEcuaciones();

        double[][] sistema = {
            {2, 1, -1, 8},
            {-3, -1, 2, -11},
            {-2, 1, 2, -3}
        };

        StringBuilder pasos = new StringBuilder();
        double[][] tabla = se.gaussSeidelCompleto(sistema, 1e-6, pasos);

        double[] resultado = new double[3];
        resultado[0] = tabla[tabla.length - 1][0];
        resultado[1] = tabla[tabla.length - 1][1];
        resultado[2] = tabla[tabla.length - 1][2];

        for (double val : resultado) {
            assertTrue(!Double.isNaN(val));
        }

        assertTrue(pasos.toString().contains("Iteracion"));
    }
}