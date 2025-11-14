/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edapppila;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Isaac
 */
public class EDappPila {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        Pila pila = new Pila(5);
        Random azar = new Random();
        
        System.out.println("INTRODUCIENDO DATOS EN LA PILA");
        
        int dato;
        while(!pila.estaLlena())
        {
            dato = 10+azar.nextInt(90);
            System.out.println("Dato insertado en la pila: "+ dato);
            pila.push(dato);
        }
        
        System.out.println("EXTRAYENEDO DATOS DE LA PILA");
        for(; !pila.estaVacia() ;)
        {
            dato = pila.pop();
            System.out.println("Dato eliminado: "+ dato);
        }
        */
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Aplicacion Pila: ");
        Pila pila = new Pila(5);
        
        char opc;
        do
        {
            System.out.println("La pila tiene 5 espacios");
            System.out.println("a) Añadir int a la pila:");
            System.out.println("b) Sacar int de la pila:");
            System.out.println("0) Salir:");
            
            opc = teclado.next().charAt(0);
            
            switch(opc)
            {
                case 'a':
                {
                    if(!pila.estaLlena())
                    {
                        try
                        {
                            System.out.println("Escribe el valor: ");
                            int n = Integer.parseInt(teclado.next());
                            pila.push(n);
                        }catch(NumberFormatException e)
                        {
                            System.out.println("Entrada no valida");
                        }
                        break;
                    }else
                    {
                        System.out.println("Error overflow");
                    }
                    break;
                }
                case 'b':
                {
                    if(!pila.estaVacia())
                    {
                        System.out.println("Valor: "+ pila.pop());
                    }else
                    {
                        System.out.println("Error underflow");
                    }
                    break;
                }
                default:
                {
                }
            }
            
        }while(opc != '0');
        
    }
    
}
