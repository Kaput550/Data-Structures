/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edapppilaplantilla;

import java.util.Scanner;

/**
 *
 * @author Isaac
 */
public class EDAppPilaPlantilla {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Aplicacion Pila: ");
        char opc;
        

        System.out.println("Escoge el tipo de pila: ");
        System.out.println("c) Char");
        System.out.println("d) Double");
        System.out.println("s) String");

        opc = teclado.next().charAt(0);

        switch(opc)
        {
            case 'c':
            {
                System.out.print("Escoge el tamaño de la pila: ");
                int tam = teclado.nextInt();

                PilaT <Character> pila = new PilaT<Character>(tam);

                do
                {
                    System.out.println("1) Añadir a la pila:");
                    System.out.println("2) Sacar de la pila:");
                    System.out.println("0) Salir:");
                    
                    opc = teclado.next().charAt(0);
                    
                    switch(opc)
                    {
                        case '1':
                        {
                            if(!pila.estaLlena())
                            {
                                
                                System.out.println("Escribe el valor: ");
                                char n = teclado.next().charAt(0);
                                pila.push(n);
                                
                            }else
                            {
                                System.out.println("\u001B[31mError overflow");
                            }
                            break;
                        }
                        case '2':
                        {
                            if(!pila.estaVacia())
                            {
                                System.out.println("Valor: "+ pila.pop());
                            }else
                            {
                                System.out.println("\u001B[31mError underflow");
                            }
                            break;
                        }
                        default:
                        {
                        }
                    }
                    
                }while(opc!= '0');

                break;
            }
            case 'd':
            {
                
                System.out.print("Escoge el tamaño de la pila: ");
                int tam = teclado.nextInt();

                PilaT <Double> pila = new PilaT<Double>(tam);
                
                do
                {                    
                    System.out.println("1) Añadir a la pila:");
                    System.out.println("2) Sacar de la pila:");
                    System.out.println("0) Salir:");
                    
                    opc = teclado.next().charAt(0);
                    
                    switch(opc)
                    {
                        case '1':
                        {
                            if(!pila.estaLlena())
                            {
                                
                                System.out.println("Escribe el valor: ");
                                double n = Double.parseDouble(teclado.next());
                                pila.push(n);
                                
                            }else
                            {
                                System.out.println("\u001B[31mError overflow");
                            }
                            break;
                        }
                        case '2':
                        {
                            if(!pila.estaVacia())
                            {
                                System.out.println("Valor: "+ pila.pop());
                            }else
                            {
                                System.out.println("\u001B[31mError underflow");
                            }
                            break;
                        }
                        default:
                        {
                        }
                    }
                    
                }while(opc!= '0');

                break;
            }
            case 's':
            {
                System.out.print("Escoge el tamaño de la pila: ");
                int tam = teclado.nextInt();

                PilaT <String> pila = new PilaT<String>(tam);
                
                do
                {                    
                    System.out.println("1) Añadir a la pila:");
                    System.out.println("2) Sacar de la pila:");
                    System.out.println("0) Salir:");
                    
                    opc = teclado.next().charAt(0);
                    
                    switch(opc)
                    {
                        case '1':
                        {
                            if(!pila.estaLlena())
                            {
                                
                                System.out.println("Escribe el valor: ");
                                String n = teclado.next();
                                pila.push(n);
                                
                            }else
                            {
                                System.out.println("\u001B[31mError overflow");
                            }
                            break;
                        }
                        case '2':
                        {
                            if(!pila.estaVacia())
                            {
                                System.out.println("Valor: "+ pila.pop());
                            }else
                            {
                                System.out.println("\u001B[31mError underflow");
                            }
                            break;
                        }
                        default:
                        {
                        }
                    }
                    
                }while(opc!= '0');
                break;
            }
            default:
            {
                System.out.println("\u001B[31m-Opción Incorreca-");
            }
        }


        
    }
    
}
