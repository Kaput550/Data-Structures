/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edappordenamientos;

import java.util.Random;

/**
 *
 * @author Isaac
 */
public class EDappOrdenamientos {

    /**
     * @param args the command line arguments
     */
    
    /*
    public static void burbujaAsc(int [] vec)
    {
        int aux;
        
        /*Hacerlo eficiente
        boolean cambio = true;
        
        for (int i = 1; (i< vec.length) && cambio; i++){
            cambio = false;
            for(int j = vec.length - 1; i<j; j--)
                if( vec[j-1] > vec[j] )
                {
                    aux = vec[j-1];
                    vec[j-1] = vec[j];
                    vec[j] = aux;
                    cambio = true;
                }
            System.out.println("***"+i+"***");
        }
        
        //Hacerlo eficiente
       
        int intercambios = 0, comparaciones = 0;
        
        for (int i = 1; (i< vec.length); i++){
           
            for(int j = vec.length - 1; i<=j; j--){
                comparaciones++;
                if( vec[j-1] > vec[j] )
                {
                    intercambios++;
                    aux = vec[j-1];
                    vec[j-1] = vec[j];
                    vec[j] = aux;
                }
            }
        }
        System.out.println("Comparaciones: "+comparaciones);
        System.out.println("Intercambios: "+intercambios);
    }*/
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        int [] v = new int [500];
        
        Random azar = new Random();
        
        for(int i = 0; i<v.length; i++)
        {
            v[i] = azar.nextInt(900)+100;
        }
        
        //int [] v = {9,6,3,10,1,5};
        
        System.out.println("Arreglo desordenado");
        for(int i = 0; i < v.length; i++)
        {
            System.out.print(v[i] + " | ");
        }
        
        
        System.out.println("");
        Ordenamientos orden= new Ordenamientos();
        orden.QuickSortAsc(v, 0, v.length-1);
        
        System.out.println("Arreglo Ordenado");
        for (int i = 0; i < v.length; i++) {
            System.out.print(v[i] + " | ");
        }
        System.out.println("");
        
        Busquedas.busquedaOg(v, 100 , 0, v.length - 1);
        
    }
    
}
