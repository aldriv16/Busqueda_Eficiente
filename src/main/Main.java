/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import generador.*;
import util.*;
import estructuras.*;

import java.util.*;

/**
 *
 * @author Aldriv
 */


public class Main {

    public static void main(String[] args) {

        String archivo = "datos.txt";

        System.out.println("Cargando datos...");
        List<Integer> datos = CargadorDatos.cargar(archivo);
        System.out.println("Datos cargados: " + datos.size());

        Random random = new Random();
        int pruebas = 1000;

        StringBuilder reporte = new StringBuilder();
        reporte.append("===== REPORTE DE RENDIMIENTO =====\n\n");

        long memoriaAntes = MedidorMemoria.memoriaUsada();
        LinkedList<Integer> lista = new LinkedList<>(datos);
        long memoriaDespues = MedidorMemoria.memoriaUsada();

        long tiempoLista = MedidorTiempo.medirBloque(() -> {
            for (int i = 0; i < pruebas; i++) {
                int numero = random.nextInt(100_000_001) - 50_000_000;
                lista.contains(numero);
            }
        });

        long memoriaLista = memoriaDespues - memoriaAntes;

        memoriaAntes = MedidorMemoria.memoriaUsada();
        ArbolBinario arbol = new ArbolBinario();
        for (int numero : datos) {
            arbol.insertar(numero);
        }
        memoriaDespues = MedidorMemoria.memoriaUsada();

        long tiempoArbol = MedidorTiempo.medirBloque(() -> {
            for (int i = 0; i < pruebas; i++) {
                int numero = random.nextInt(100_000_001) - 50_000_000;
                arbol.buscar(numero);
            }
        });

        long memoriaArbol = memoriaDespues - memoriaAntes;

      
        memoriaAntes = MedidorMemoria.memoriaUsada();
        HashSet<Integer> hash = new HashSet<>(datos);
        memoriaDespues = MedidorMemoria.memoriaUsada();

        long tiempoHash = MedidorTiempo.medirBloque(() -> {
            for (int i = 0; i < pruebas; i++) {
                int numero = random.nextInt(100_000_001) - 50_000_000;
                hash.contains(numero);
            }
        });

        long memoriaHash = memoriaDespues - memoriaAntes;

     
        memoriaAntes = MedidorMemoria.memoriaUsada();
        ArrayList<Integer> arreglo = new ArrayList<>(datos);
        Collections.sort(arreglo);
        memoriaDespues = MedidorMemoria.memoriaUsada();

        long tiempoArreglo = MedidorTiempo.medirBloque(() -> {
            for (int i = 0; i < pruebas; i++) {
                int numero = random.nextInt(100_000_001) - 50_000_000;
                Collections.binarySearch(arreglo, numero);
            }
        });

        long memoriaArreglo = memoriaDespues - memoriaAntes;

       
        reporte.append(String.format("%-20s %-20s %-20s %-15s\n",
                "Estructura", "Tiempo Promedio (ns)", "Memoria (bytes)", "Complejidad"));

        reporte.append("--------------------------------------------------------------------------\n");

        reporte.append(String.format("%-20s %-20d %-20d %-15s\n",
                "Lista Enlazada", tiempoLista / pruebas, memoriaLista, "O(n)"));

        reporte.append(String.format("%-20s %-20d %-20d %-15s\n",
                "Arbol Binario", tiempoArbol / pruebas, memoriaArbol, "O(log n)*"));

        reporte.append(String.format("%-20s %-20d %-20d %-15s\n",
                "Tabla Hash", tiempoHash / pruebas, memoriaHash, "O(1)"));

        reporte.append(String.format("%-20s %-20d %-20d %-15s\n",
                "Arreglo Ordenado", tiempoArreglo / pruebas, memoriaArreglo, "O(log n)"));

        System.out.println(reporte.toString());

        ReporteResultados.generarReporte(reporte.toString());
    }
}