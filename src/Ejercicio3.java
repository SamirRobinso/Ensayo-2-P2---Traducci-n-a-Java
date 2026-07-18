
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Samir Robinson Gonzalez
 */
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad;

        System.out.print("Ingrese la edad de la persona: ");
        edad = sc.nextInt();

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        }

        sc.close();
        
    }
}
