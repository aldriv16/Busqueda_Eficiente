/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author Aldriv
 */

public class MedidorMemoria {

    public static long memoriaUsada() {
        Runtime runtime = Runtime.getRuntime();
        runtime.gc(); // Forzar limpieza

        long memoriaTotal = runtime.totalMemory();
        long memoriaLibre = runtime.freeMemory();

        return memoriaTotal - memoriaLibre;
    }
}