/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edappordenamientos;

/**
 *
 * @author Isaac
 */
public class Busquedas {
    public static void busquedaOg(int [] v, int x ,int izq, int der)
    {        
        int pivote = v[(izq+der) / 2];
        
        if(x < v[0] || x>v[v.length-1]){
            System.out.println("Valor no encontrado");
        }else if(pivote == x)
        {
            System.out.println("Valor encontrado en el indice: "+((izq+der) / 2));
        }else if( pivote < x && der < v.length-1 && v[((izq+der) / 2) + 1] > x)
        {
            System.out.println("Valor no encontrado");
        }else if( pivote > x && izq > 0 && v[((izq+der) / 2) - 1 ] < x)
        {
            System.out.println("Valor no encontrado");
        }
        else if( pivote < x) 
        {
            busquedaOg(v, x, (izq+der) / 2 , der);
        }else if( pivote > x) 
        {
            busquedaOg(v, x, izq, (izq+der) / 2 );
        }
        
    }
    
    public static void busquedaBinaria(int [] v, int x)
    {
        boolean noEncontrado = true;
        int i, li, ls;
        i = 0;
        li = 0;
        ls = v.length-1;
        while(li<ls && noEncontrado)
        {
            i = (ls+li)/2;
            if(v[i] == x)
            {
                System.out.println("Número encontrado en la pos: "+i);
            }else if(v[i]<x)
            {
                li = i + 1;
            }else if(v[i]>x)
            {
                li = i -1;
            }
        }
    }
    
}
