/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edexamenordenamientos;

import java.util.Random;

/**
 *
 * @author Isaac
 */
public class EDExamenOrdenamientos {

    /**
     * @param args the command line arguments
     */
    
    public static void seleccion(int [] v)
    {
        int comp, inter;
        comp = 0;
        inter = comp;
        int mayor = 0;
        int k = 0;
        for(int i = 0; i < (v.length - 1); i++)
        {
            mayor = v[i];
            k = i;
            for( int j = i+1; j < v.length; j++)
            {
                comp++;
                if(v[j]>mayor)
                {
                    mayor = v[j];
                    k = j;
                }
            }
            inter++;
            v[k] = v[i];
            v[i] = mayor;
        }
        System.out.println("Comparaciones: "+ comp);
        System.out.println("Intercambios: "+ inter);
    } 
    
    public static void main(String[] args) {
        // TODO code application logic here
        int [] vec = {14,25,17,3,6};
        seleccion(vec);
        
        for(int i : vec)
        {
            System.out.print(i+" | ");
        }
        System.out.println("");
        
        /*Prueba con 500 datos*/
        int [] vec2 = new int[500];
        Random azar = new Random();
        for(int i = 0; i< vec2.length; i++)
        {
            vec2[i] = azar.nextInt(900)+100;
        }
        seleccion(vec2);
        
        System.out.println("***Prueba con 500 datos***");
        for(int i : vec2)
        {
            System.out.print(i+" | ");
        }
        System.out.println("");
    }
    
}
