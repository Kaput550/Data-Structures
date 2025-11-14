/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edappmatematicasrecursivas;

import java.util.Scanner;

/**
 *
 * @author Isaac
 */
public class Menu {
    public static char opciones()
    {
        char opc;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Métodos Recursivos");
        System.out.println("1. Factorial");
        System.out.println("2. Invertir entero");
        System.out.println("3. Convertir entero a binario");
        System.out.println("4. Serie de fibonacci");
        System.out.println("0. Salir");
        
        opc = teclado.next().charAt(0);
        return opc;
    }
}
