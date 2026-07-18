
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Samir Robinson Gonzalez
 */
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        int cantidad = 10;

        System.out.println("Ingrese " + cantidad + " números enteros:");
        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Número " + i + ": ");
            suma = suma + sc.nextInt();
        }

        double promedio = (double) suma / cantidad;

        System.out.println("--- Resultados ---");
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);

        sc.close();
    }
}
