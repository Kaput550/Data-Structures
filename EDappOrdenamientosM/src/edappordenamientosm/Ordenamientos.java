/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edappordenamientosm;

/**
 *
 * @author Isaac
 */
public class Ordenamientos {
    
    private int interc, comp;
    
    public static void burbujaAsc(int [] vec)
    {
        int aux;
        
        int comp = 0;
        int interc = comp;
        
        for (int i = 1; (i< vec.length); i++){
            for(int j = vec.length - 1; i<=j; j--){
                comp++;
                if( vec[j-1] > vec[j] )
                {
                    interc++;
                    aux = vec[j-1];
                    vec[j-1] = vec[j];
                    vec[j] = aux;
                }
            }
        }
        System.out.println("Comparaciones: "+comp);
        System.out.println("Intercambios: "+interc);
    }
    
    public static void burbujaAscConBandera(int [] vec)
    {
        int aux;
        
        //Hacerlo eficiente
        
        boolean cambio = true;
        
        for (int i = 1; (i< vec.length) && cambio; i++){
            cambio = false;
            for(int j = vec.length - 1; i<=j; j--)
                if( vec[j-1] > vec[j] )
                {
                    aux = vec[j-1];
                    vec[j-1] = vec[j];
                    vec[j] = aux;
                    cambio = true;
                }

        }
    }
    public static void burbujaDesConBandera(int [] vec)
    {
        int aux;
        
        //Hacerlo eficiente
        
        boolean cambio = true;
        
        for (int i = 1; (i< vec.length) && cambio; i++){
            cambio = false;
            for(int j = vec.length - 1; i<=j; j--)
                if( vec[j-1] < vec[j] )
                {
                    aux = vec[j-1];
                    vec[j-1] = vec[j];
                    vec[j] = aux;
                    cambio = true;
                }

        }
    }
    
    public static void burbujaDes(int [] vec)
    {
        int aux;
        
        for (int i = 1; (i< vec.length); i++){

            for(int j = vec.length - 1; i<=j; j--)
                if( vec[j-1] < vec[j] )
                {
                    aux = vec[j-1];
                    vec[j-1] = vec[j];
                    vec[j] = aux;
                }

        }
    }
    

    
    public static void shacke(int [] vec)
    {
        int a, b, c, d, aux;
        c = 1;
        b = vec.length -1;
        d = vec.length -1;
        
        int cambios = 0, vueltas = 0;
        
        do
        {
            for(a = d; a>=c; --a)
            {
                vueltas++;
                if(vec[a - 1] > vec[a])
                {
                    cambios++;
                    
                    aux = vec[a-1];
                    vec[a-1] = vec[a];
                    vec[a] = aux;
                    b = a;
                }
            }
            
            c = b+1;
            for(a = c; a<d+1; ++a)
            {
                vueltas++;
                if(vec[a-1] > vec[a])
                {
                    cambios++;
                    
                    aux = vec[a-1];
                    vec[a-1] = vec[a];
                    vec[a] = aux;
                    b = a;
                }
            }
            
            d = b-1;
        }while(c<=d);   
        
        System.out.println("\u001b[34mNumero de vueltaS:" + vueltas);
        System.out.println("\u001b[34mNumero de cambios:" + cambios);
        
    }
    
    public static void shellAsc(int [] vec)
    {
        boolean band;
        int aux, i, inc;
        int comp, interc;
        comp = interc = 0;
        
        inc = vec.length;
        
        while( inc > 1)
        {
            inc /= 2;
            band = true;
            while(band)
            {
                band = false;
                i = 0;
                while( (i+inc) < vec.length )
                {
                    comp++;
                    if(vec[i] > vec[i+inc])
                    {
                        interc++;
                        aux = vec[i];
                        vec[i] = vec[i+inc];
                        vec[i + inc] = aux;
                        
                        band = true;
                    }
                    i++;
                }
            }
        }
        
        System.out.println("Comparaciones: "+ comp);
        System.out.println("Intercambios: "+ interc);
        
    }
    
    public static void shellDesc(int [] vec)
    {
        boolean band;
        int aux, i, inc;
        int comp, interc;
        comp = interc = 0;
        
        inc = vec.length;
        
        while( inc > 1)
        {
            inc /= 2;
            band = true;
            while(band)
            {
                band = false;
                i = 0;
                while( (i+inc) < vec.length )
                {
                    comp++;
                    if(vec[i] < vec[i+inc])
                    {
                        interc++;
                        aux = vec[i];
                        vec[i] = vec[i+inc];
                        vec[i + inc] = aux;
                        
                        band = true;
                    }
                    i++;
                }
            }
        }
        
        System.out.println("Comparaciones: "+ comp);
        System.out.println("Intercambios: "+ interc);
        
    }
    
    
    public static void shellAsc2(int [] vec)
    {
        int comp, interc;
        comp = interc = 0;
        int i, j, k, w, aux;
        
        /*En un arreglo se almacenan los valores de la secuencia
        seleccionada 
        */
        int [] a = {9,5,3,1};
        for(w = 0; w<a.length; w++)
        {
            k = a[w];
            
            for(i = k; i< vec.length; i++)
            {
                aux = vec[i];
                j = i - k;
                comp++;
                while( j>= 0 && aux < vec[j] && j <= vec.length) //(j>= 0 && aux < vec[i] && j<= vec.length)
                {
                    //vec[i + k] = vec[j];
                    vec[j+k] = vec[j];
                    j -= k; 
                    interc++;
                }
                vec[j + k] = aux;
            }
        }
        System.out.println("Comparaciones: "+ comp);
        System.out.println("Intercambios: "+ interc);
    }
    
    public void QuickSortAsc(int [] vec, int izq, int der)
    {
        comp = interc = 0;
        quickSortAsc(vec, izq, der);
        System.out.println("Comparaciones: "+comp);
        System.out.println("Intercambios: "+interc);
    }
    
    public void quickSortAsc(int [] vec, int izq, int der)
    {
        int i, j, pivote, aux;
        i = izq;
        j = der;
        pivote = vec[(izq + der)/2];
        
        do
        {
            comp++;
            while(vec[i] < pivote && i < der)
            {
                i++;
                comp++;
            }
            comp++;
            while(vec[j] > pivote && j> izq)
            {
                j--;
                comp++;
            }
            if( i <= j)
            {
                interc++;
                aux = vec[i];
                vec[i] = vec[j];
                vec[j] = aux;
                i++;
                j--;
            }
        }while(i <= j);
        
        //En los if se definen los grupos
        if(izq < j)
            quickSortAsc(vec, izq, j);
        if(i < der)
            quickSortAsc(vec, i, der);
        
    }
    
}
