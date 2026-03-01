/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package generador;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
/**
 *
 * @author Aldriv
 */
public class GeneradorDatos {
    public static void generarArchivo(String nombreArchivo, int cantidad){
        Random random = new Random();
        try (BufferedWriter writer = new BufferedWriter (new FileWriter(nombreArchivo))){
            for(int i = 0; i < cantidad; i++){
                int numero = random.nextInt(100_000_001) - 50_000_000;
                writer.write(String.valueOf(numero));
                writer.newLine();
            }
            System.out.println("Archivo Generado Correctamente");
        } catch (IOException e){
            e.printStackTrace();
        }
    }
    
}
