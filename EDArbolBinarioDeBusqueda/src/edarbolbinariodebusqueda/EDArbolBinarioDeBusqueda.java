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
public class EDArbolBinarioDeBusqueda {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int [] vec = {72,35,96,29,88,122,58,111,16,43,132,55};
        
        ArbolBinarioDeBusqueda arbol = new ArbolBinarioDeBusqueda();
        System.out.println("Insertando datos en el arbol");
        
        for(int i : vec)
        {
            System.out.print(i +" , ");
            arbol.insertar(i);
        }
        
        System.out.println("");
        
        System.out.println("Recorrido en Inorden: ");
        arbol.recorridoInorden();
        System.out.println("////////////");
        System.out.println("Recorrido en Preorden: ");
        arbol.recorridoPreorden();
        System.out.println("////////////");
        System.out.println("Recorrido en Post: ");
        arbol.recorridoPostorden();
        System.out.println("////////////");
    }
    
}
