/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edapplistaenlazadaodgui;

/**
 *
 * @author Isaac
 */
public class ListaEnlazadaOrdenada {
    Nodo primero;
    Nodo actual;
    public ListaEnlazadaOrdenada()
    {
    }
    
    public void insertar(int c, String p, double pre)
    {
        Nodo anterior;
        if(listaVacia() ||  primero.clave > c)
        {
            primero = new Nodo(c, p, pre, primero);
        }else
        {
            anterior = primero;
            while( (anterior.sig != null) && (anterior.sig.clave <= c) )
            {
                anterior = anterior.sig;
            }
            anterior.sig = new Nodo(c, p, pre, anterior.sig);
        }
    }
    
    public boolean listaVacia()
    {
        if(primero == null)
        {
            return true;
        }
        return false;
    }
    
    public void mostrar()
    {
        Nodo aux;
        aux = this.primero;
        
        while(aux != null)
        {
            System.out.print(" | " +aux.clave + " -> " );
            aux = aux.sig;
        }
        System.out.println("null");
        System.out.println();
    }
    
    /*
    public void borrar(int val)
    {
        Nodo aux;
        aux = this.primero;
        
        boolean bandera = true;
        
        if(listaVacia()){
            System.out.println("La lista está vacia");
        }
        
        else
        {
            while(aux.sig != null)
            {
                if(aux.sig.valor == val && aux.sig.sig != null){
                    aux.sig = aux.sig.sig;
                    bandera=false;
                }else if(aux.sig.valor == val && aux.sig.sig == null){
                    aux.sig = null;
                    bandera=false;
                }
                aux = aux.sig;
            }
            if(bandera)
            {
                System.out.println("El valor no está en la lista");
            }
        }
        
    }*/
    
    public void borrar(int c)
    {
        Nodo aux;
        aux = this.primero;
        
        Nodo anterior =aux;
        
        boolean bandera = true;
        
        if(listaVacia()){
            System.out.println("La lista está vacia");
        }
        else
        {
            while(aux != null)
            {
                if(aux.clave == c && aux.sig != null)
                {
                    anterior.sig = aux.sig;
                    bandera = false;
                }else if(aux.clave == c && aux.sig == null)
                {
                    anterior.sig = null;
                    bandera = false;
                }
                anterior = aux;
                aux = aux.sig;
            }
        }
        if(bandera){ //cambiar para gui
            //System.out.println("El valor no está en la lista");
        }
    }
}
