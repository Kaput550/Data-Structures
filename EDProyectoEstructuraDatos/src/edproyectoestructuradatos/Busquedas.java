/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edproyectoestructuradatos;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Isaac
 */
public class Busquedas {
    public static void busquedaBinariaOg(Producto [] v, int x ,int izq, int der, DefaultTableModel modelo)
    {        
        int pivote = v[(izq+der) / 2].getClave();
        
        if(x < v[0].getClave() || x>v[der].getClave()){
             JOptionPane.showMessageDialog(null, "Clave no encontrada");
             modelo.setRowCount(0);
        }else if(pivote == x)
        {
            JOptionPane.showMessageDialog(null, "Clave encontrada");
            modelo.setRowCount(1);
            
            modelo.setValueAt(v[(izq+der) / 2].getClave(), 0, 0);
            modelo.setValueAt(v[(izq+der) / 2].getProducto(), 0, 1);
            modelo.setValueAt(v[(izq+der) / 2].getPrecio(), 0, 2);
            
        }else if( pivote < x && v[((izq+der) / 2) + 1].getClave() > x) // der < v.length-1 && va en medio
        {
            JOptionPane.showMessageDialog(null, "Clave no encontrada");
            modelo.setRowCount(0);
        }else if( pivote > x  && v[((izq+der) / 2) - 1 ].getClave() < x) // && izq > 0  va en medio
        {
            JOptionPane.showMessageDialog(null, "Clave no encontrada");
            modelo.setRowCount(0);
        }
        else if( pivote < x) 
        {
            busquedaBinariaOg(v, x, (izq+der) / 2 , der, modelo);
        }else if( pivote > x) 
        {
            busquedaBinariaOg(v, x, izq, (izq+der) / 2, modelo );
        }
        
    }
    
    public static void busquedaBinariaGUI(Producto [] v, int x, int limite, DefaultTableModel modelo)
    {
        boolean noEncontrado = true;
        int i, li, ls;
        i = 0;
        li = 0;
        ls = limite-1;
        while(li<ls && noEncontrado)
        {
            i = (ls+li)/2;
            if(v[i].getClave() == x)
            {
                JOptionPane.showMessageDialog(null, "Valor encontrado");
                modelo.setRowCount(1);
                modelo.setValueAt(v[i].getClave(), i, 0);
                modelo.setValueAt(v[i].getProducto(), i, 1);
                modelo.setValueAt(v[i].getPrecio(), i, 2);
                break;
            }else if(v[i].getClave()<x)
            {
                li = i + 1;
            }else if(v[i].getClave()>x)
            {
                li = i -1;
            }
        }
    }
    
}
