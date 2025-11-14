/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edapphashmodulo;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Isaac
 */
public class EDappHashModulo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int [] vec = new int [7];
        
        Random azar = new Random();
        
        for(int i = 0; i<vec.length; i++)
        {
            int key  = azar.nextInt(90)+10;
            System.out.println("Clave: "+ key);
            int indice = Hash.modulo(vec, key, vec.length);
            
            vec[indice] = key;
            System.out.println("Datos ubicados en el arreglo por Hash");
        }
        
        for(int i = 0; i < vec.length; i++)
        {
            System.out.println("vec["+(i+1)+"]: "+vec[i]);
        }
        char resp;
        Scanner teclado = new Scanner(System.in);
        do{
            System.out.println("Dato a buscar: ");
            int dato = teclado.nextInt();
            int pos = Hash.buscar(vec, dato, vec.length);
            if(pos == 0)
            {
                System.out.println("Dato no encontrado");
            }else
            {
                System.out.println("Dato encontrado en la posicion: "+(pos+1));
            }
            System.out.println("Buscar otro: s|n");
            resp = Character.toLowerCase(teclado.next().charAt(0));
        }while(resp == 's');
        
    }
    
}
