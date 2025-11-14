/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edexamen2;

/**
 *
 * @author Isaac
 */
public class EDExamen2 {

    /**
     * @param args the command line arguments
     */
    
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        for(int i = 0; i <= 6; i++)
        {
            for(int ii = 0; ii<= i; ii++)
            {
                System.out.print(MatematicasRec.Exa2(i,ii)+"  ");
            }
            System.out.println("");
        }
        
        System.out.println("");
        System.out.println("");
        System.out.println("");
        
        MatematicasRec.Hanoi(3,1,2,3);
        
    }
    //investigar el metodo para resolver el juego Torres de Hanoi
    //Realizar la prueba de escritorio, subir la captura mañana antes de las 20hrs
    
    
}
