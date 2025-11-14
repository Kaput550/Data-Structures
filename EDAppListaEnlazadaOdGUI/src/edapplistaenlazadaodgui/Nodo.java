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
public class Nodo {
    int clave;
    String producto;
    double precio;
    Nodo sig;
    
    public Nodo(int c, String p, double pre, Nodo nodo)
    {
        clave = c;
        precio = pre;
        producto = p;
        sig = nodo;
    }
    
}
