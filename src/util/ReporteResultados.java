/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Aldriv
 */


public class ReporteResultados {

    public static void generarReporte(String contenido) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("reporte.txt"))) {

            writer.write(contenido);
            System.out.println("Reporte generado correctamente.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}