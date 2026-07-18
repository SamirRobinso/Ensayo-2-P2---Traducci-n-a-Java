
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Samir Robinson Gonzalez
 */
public class Ejercicio2 {
    public static void main(String[] args) {
        int num1;
        int num2;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número entero: ");
        num1 = sc.nextInt();

        System.out.print("Ingrese el segundo número entero: ");
        num2 = sc.nextInt();

        System.out.println("--- Resultados ---");
        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicación: " + (num1 * num2));
        
        if (num2 != 0) {
            System.out.println("División: " + ((double)num1 / num2));
            System.out.println("Residuo: " + (num1 % num2));
        } else {
            System.out.println("División: No se puede dividir por cero");
            System.out.println("Residuo: No se puede calcular el residuo por cero");
        }

        sc.close();
    }
}
