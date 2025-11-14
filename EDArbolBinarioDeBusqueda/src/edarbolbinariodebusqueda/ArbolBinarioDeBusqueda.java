/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edarbolbinariodebusqueda;

/**
 *
 * @author Isaac
 */
public class ArbolBinarioDeBusqueda {
    private class nodoArbol
    {
        private int dato;
        private ArbolBinarioDeBusqueda der;
        private ArbolBinarioDeBusqueda izq;
        
        private void nodoArbol()
        {
            dato = 0;
            der = null;
            izq = null;
        }
    }
        nodoArbol raiz;
        private void ArbolBinarioDeBusqueda()
        {
            raiz = new nodoArbol();
        }
    
        public void insertar(int valor)
        {
            if(estaVacio())
            {
                nodoArbol nuevo = new nodoArbol();
                nuevo.dato = valor;
                nuevo.der = new ArbolBinarioDeBusqueda();
                nuevo.izq = new ArbolBinarioDeBusqueda();
            }
            else
            {
                if(valor > raiz.dato)
                {
                    (raiz.der).insertar(valor);
                }else if(valor < raiz.dato)
                {
                    raiz.izq.insertar(valor);
                }
            }
        }
        
        public boolean estaVacio()
        {
            return raiz == null;
        }
        
        public void recorridoInorden() //IZQ RAIZ DER
        {
            if(!estaVacio())
            {
                raiz.izq.recorridoInorden();
                System.out.print(raiz.dato + " , ");
                raiz.der.recorridoInorden();
            }
        }
        
        public void recorridoPostorden() //IZQ DER RAIZ
        {
            if(!estaVacio())
            {
                raiz.izq.recorridoPostorden();
                raiz.der.recorridoPostorden();
                System.out.print(raiz.dato + " , ");
            }
        }
        
        public void recorridoPreorden() //IZQ DER RAIZ
        {
            if(!estaVacio())
            {   
                System.out.print(raiz.dato + " , ");
                raiz.izq.recorridoPreorden();
                raiz.der.recorridoPreorden();

            }
        }
    
}
