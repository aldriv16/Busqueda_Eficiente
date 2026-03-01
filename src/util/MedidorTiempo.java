/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author Aldriv
 */
public class MedidorTiempo {

    public static long medirBloque(Runnable bloque) {

        long inicio = System.nanoTime();
        bloque.run();
        long fin = System.nanoTime();

        return fin - inicio;
    }
}