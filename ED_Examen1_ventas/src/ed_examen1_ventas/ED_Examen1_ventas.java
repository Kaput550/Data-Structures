/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ed_examen1_ventas;

import java.text.DecimalFormat;

/**
 *
 * @author Isaac
 */
public class ED_Examen1_ventas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int [][] valores = {{100,100,50,200,200,100},
                            {200,250,150,50,230,210},
                            {90,80,50,250,260,100},
                            {120,110,110,210,114,129},
                            {210,110,100,100,100,200}};
        
        Matrix ventas = new Matrix(valores);
        
        System.out.println("Ventas: ");
        
        for(int r = 0; r < ventas.renglones(); r++)
        {
            System.out.print("[ ");
            for(int c = 0; c<ventas.columnas(); c++)
            {
                System.out.print(ventas.valor(r, c) + " | ");
            }
            System.out.println(" ]");
        }
        
        System.out.println("\u001B[34mPromedio total: "+ventas.promedioTotal());
        
        System.out.print("\u001B[34mventas por mes: [ ");
        for(int i = 0; i< ventas.columnas(); i++)
        {
            System.out.print("\u001B[34m "+ventas.promedioColumna(i) + " |");
        }
        System.out.println("\u001B[34m ]");
        
        System.out.println("\u001B[34mPromedio por sucursal: ");
        
        DecimalFormat formato = new DecimalFormat("0.#");
        
        for(int i = 0; i< ventas.renglones(); i++)
        {
            System.out.println("\u001B[34m[ "+formato.format(ventas.promedioRenglon(i))+ " ]");
        }
    }
    
}
