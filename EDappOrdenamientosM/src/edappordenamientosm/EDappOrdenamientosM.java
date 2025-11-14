/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edappordenamientosm;

import java.util.Random;

/**
 *
 * @author Isaac
 */
public class EDappOrdenamientosM {

    /**
     * @param args the command line arguments
     */
    
    //Mostrar vector
    
    public static void mostrarVec(int [] vec)
    {
        for(int i : vec)
        {
            System.out.print(i + " | ");
        }
        System.out.println("");
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        
        int [] vec = new int [500];
        
        Random azar = new Random();
        
        for(int i = 0; i < vec.length; i++)
        {
            vec[i] = azar.nextInt(900)+100;
        }
        
        mostrarVec(vec);
        
        char opc = '*';
        
        while(opc != '0')
        {
            opc = Menu.invocar();
            switch(opc)
            {
                case '1':
                {
                    Ordenamientos.burbujaAsc(vec);
                    mostrarVec(vec);
                    break;
                }
                case '2':
                {
                    Ordenamientos.burbujaAscConBandera(vec);
                    mostrarVec(vec);
                    break;
                }
                case '3':
                {
                    Ordenamientos.burbujaDes(vec);
                    mostrarVec(vec);
                    break;
                }
                case '4':
                {
                    Ordenamientos.burbujaDesConBandera(vec);
                    mostrarVec(vec);
                    break;
                }
                case '5':
                {
                    Ordenamientos.shacke(vec);
                    mostrarVec(vec);
                    break;
                }
                case '6':
                {
                    Ordenamientos.shellAsc(vec);
                    mostrarVec(vec);
                    break;
                }
                case '7':
                {
                    Ordenamientos.shellDesc(vec);
                    mostrarVec(vec);
                    break;
                }
                case '8':
                {
                    Ordenamientos.shellAsc2(vec);
                    mostrarVec(vec);
                    break;
                }
                case '9':
                {
                    Ordenamientos ord = new Ordenamientos();
                    ord.QuickSortAsc(vec, 0,vec.length - 1);
                    mostrarVec(vec);
                    break;
                }
                default:
                {
                    System.out.println("Respuesta no valida");
                    break;
                }
            }
        }
        
    }
    
}
