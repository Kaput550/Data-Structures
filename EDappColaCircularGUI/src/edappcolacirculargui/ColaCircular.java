/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edappcolacirculargui;

import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Isaac
 */
public class ColaCircular {
    int [] datos;
    int p, u;
    int max;
    
    ColaCircular (int n)
    {
        datos = new int [max = n];
        p = u = -1;
    }
    
    public void insertar(int dato)
    {
        if( ((u == max - 1) && p == 0) || (u+1 == p)){
            System.out.println("Desbordamiento");
        }else if(u == max - 1)
        {
            u = 0;
        }
        else
        {
            u++;
        }
        
        datos[u] = dato;
        if(p == -1)
            p = 0;
    }
    
    public void eliminar()
    {
        if(p == -1)
        {
            System.out.println("Subdesbordamiento");
        }else
        {
            datos[p] = -1;
            
            if(p == u) //si hay un solo elemento
            {
                p = u= -1;
            }else if(p == max - 1)
            {
                p = 0;
            }else{
                p++;
            }
            
        }
    }
    
    public boolean estaVacia()
    {
        return p == -1;
    }
    
    public boolean estaLlena()
    {
        int result = (u+1) % max;
        return (result == p);
    }
    
    public void mostrar(DefaultTableModel modelo)
    {
        modelo.setRowCount(0);
        for(int i = 0; i < max; i ++)
        {
            modelo.insertRow(i, new Object [] {datos[i]});
        }
    }
    
}
