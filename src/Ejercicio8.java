
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Samir Robinson Gonzalez
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String passwordCorrecta = "java2026";
        String intento;

        do {
            System.out.print("Ingrese una contraseña: ");
            intento = sc.nextLine();
        } while (!intento.equals(passwordCorrecta));

        System.out.println("Acceso concedido.");

        sc.close();
    }
}
