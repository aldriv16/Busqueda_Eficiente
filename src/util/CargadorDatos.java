/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import java.io.*;
import java.util.*;
/**
 *
 * @author Aldriv
 */
public class CargadorDatos {
    public static List<Integer> cargar(String nombreArchivo) {
        List<Integer> lista = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))){
            String linea;
            while((linea = br.readLine()) != null){
                lista.add(Integer.parseInt(linea));
            }
        }catch (IOException e){
            e.printStackTrace();
        }
        return lista;
    }
}
