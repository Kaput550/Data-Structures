/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edappordenamientosm;

import java.util.Scanner;

/**
 *
 * @author Isaac
 */
public class Menu {
    public static char invocar()
    {
        System.out.println("Menu ordenamientos: ");
        System.out.println("1. Burbuja Ascendente: ");
        System.out.println("2. Burbuja Ascendente con bandera: ");
        System.out.println("3. Burbuja Descendente: ");
        System.out.println("4. Burbuja Descendente con bandera: ");
        System.out.println("5. Shacke: ");
        System.out.println("6. Shell Ascendente");
        System.out.println("7. Shell Descendente");
        System.out.println("8. Shell2 Ascendente");
        System.out.println("9. Quick Sort Ascendente");
        System.out.println("0. Salir");

        System.out.print("Tu respuesta: ");
        Scanner teclado = new Scanner(System.in);
        char opc = teclado.next().charAt(0);
        
        return opc;
        
    }
}
