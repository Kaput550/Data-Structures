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
public class EDappMatematicasRecursivas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        char opc;
        
        Scanner teclado = new Scanner(System.in);
        
        do{
            switch (opc  = Menu.opciones()) 
            {
                case '1':
                {
                    System.out.print("Escribe el número entero (<13): ");
                    int n;
                    try
                    {
                        n = Integer.parseInt(teclado.next());
                    }catch (NumberFormatException e)
                    {
                        System.out.println("\u001B[31mError de entrada, no es un entero\u001B[0m");
                        System.out.println("\u001B[31mValor default: 12\u001B[0m");
                        n = 12;
                    }

                    if( n >12 ){
                        System.out.println("\u001B[31mError. El numero es mayor a 12\u001B[0m");
                    }else{
                        System.out.println("\u001B[34mEl factorial de "+n+" es: "+MatematicasRec.factorial(n) + "\u001B[0m");
                    }
                    break;
                }
                case '2':{
                    System.out.print("Escribe el número entero: ");
                    int n;
                    try
                    {
                        n = Integer.parseInt(teclado.next());
                    }catch (NumberFormatException e)
                    {
                        System.out.println("\u001B[31mError de entrada, no es un entero\u001B[0m");
                        System.out.println("\u001B[31mValor default: 123456\u001B[0m");
                        n = 123456;
                    }
                    System.out.print("\u001B[34m");
                    MatematicasRec.invertir(n);
                    System.out.println("\u001B[0m");
                    break;
                }
                case '3':
                {
                    System.out.print("Escribe el número entero: ");
                    int n;
                    try
                    {
                        n = Integer.parseInt(teclado.next());
                    }catch (NumberFormatException e)
                    {
                        System.out.println("\u001B[31mError de entrada, no es un entero\u001B[0m");
                        System.out.println("\u001B[31mValor default: 65\u001B[0m");
                        n = 65;
                    }
                    
                    System.out.println("\u001B[34m"+MatematicasRec.intABinario(n)+"\u001B[0m");
                    
                    break;
                }
                case '4':
                {
                    System.out.print("Escribe el número de terminos: ");
                    int n;
                    try
                    {
                        n = Integer.parseInt(teclado.next());
                    }catch (NumberFormatException e)
                    {
                        System.out.println("\u001B[31mError de entrada, no es un entero\u001B[0m");
                        System.out.println("\u001B[31mValor default: 5\u001B[0m");
                        n = 5;
                    }
                    System.out.println("\u001B[34mFibonacci("+ n + "): "+MatematicasRec.fibonacciIterativo(n) + "\u001B[0m");
                    break;
                }
            }
        }while(opc != '0');
    }
    
}
