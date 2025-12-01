/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicas;

import java.nio.file.SecureDirectoryStream;
import java.util.Scanner;
import java.util.zip.InflaterInputStream;

/**
 *
 * @author Lab3
 */
public class practica6 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        String  tamaño, tipo;
        float precio= 140f, total , kilos;
        
        System.out.println("tipo de uva ( A o B)");
        tipo = leer.next();
        System.out.println("tamaño de uva ( 1o 2)");
        tamaño = leer.next();
        System.out.print("cantidad de kilo");
        kilos = leer.nextFloat();
        
        
        
       
    }
    
}
