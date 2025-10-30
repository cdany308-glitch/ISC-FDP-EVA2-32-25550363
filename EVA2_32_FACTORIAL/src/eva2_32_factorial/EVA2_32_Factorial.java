/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva2_32_factorial;
import java.util.Scanner;

public class EVA2_32_Factorial {
    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int numero;
        int factorial = 1;

        System.out.print("Ingresa un número: ");
        numero = captu.nextInt();

        for (int i = numero; i >= 1; i--) {
            factorial = factorial * i;
        }

        System.out.println("El factorial de " + numero + " es: " + factorial);

        captu.close();
    }
}
        
    
    

