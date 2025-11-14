/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edapphashmodulo;

/**
 *
 * @author Isaac
 */
public class Hash {
    public static int modulo(int [] vec, int clave, int n)
    {
        int pos;
        // Determinar si N es primo, si no, buscar el primo más proximo. 
        pos = clave % n;
        for(;;)
        {// EL ARREGLO ESTÁ INCIALIZADO A CERO
            if(vec[pos] != 0) // Está ocupado y hay colision
                pos++;
            else
                break;
            
            if(pos >= n)
                pos = 0;
        }// fin del ciclo for
        
        return pos;
    }
    
    public static int buscar (int [] vec, int clave, int n)
    {
        int pos, band = 0;
        pos = clave % n;
        for(;;)
        {
            if(vec[pos] != clave)
                pos++;
            else
                break; // Encontró la clave
            band ++;
            if(band < n)
                return -1;
        }
        return pos;
    }
    
}
