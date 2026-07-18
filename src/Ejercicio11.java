import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Samir Robinson Gonzalez
 */
public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double numero; 
        int cantidad = 10;

        System.out.println("Ingrese " + cantidad + " números:");
        System.out.print("Número 1: ");
        numero = sc.nextDouble();
        double mayor = numero; 
        double menor = numero;

        for (int i = 2 ; i <= cantidad; i++) {
            System.out.print("Número " + i + ": ");
            numero = sc.nextDouble();

            
            if (numero > mayor) {
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("--- Resultados ---");
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);

        sc.close();
    }
}

