package juegoestructuradatos;

//import .*;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Isaac
 */
public class Caracter {
    
    public static char aMayuscula(char letra)
    {
        if(letra>='a' && letra <='z'){ //Validar si es letra y es mayuscula
            letra =(char) (letra-('a'-'A'));
        }
        return letra;
    }
    public static char aMinuscula(char letra)
    {
        if(letra>='A' && letra <='Z'){ //Validar si es letra y es mayuscula
            letra =(char) (letra+('a'-'A'));
        }
        return letra;
    }
    
    public static boolean esMinuscula(char letra)
    {            //97          //122
        if(letra>='a' && letra <='z')
            return true;
        return false;
    }
    
    public static boolean esMinuscula1(char letra)
    {            //97          //122
        return(letra>='a' && letra <='z');
    }
    
    public static boolean esMayuscula(char letra)
    {
        if(letra>='A' && letra <='Z')
            return true;
        return false;
    }
    
    public static boolean esDigito(char letra)
    {
        if(letra>='0' && letra <='9')
            return true;
        return false;
    }
    
    public static boolean esSignoPuntuacion(char letra)
    {
        if(letra=='.' || letra == ',' || letra == ';' || letra == ':' )
            return true;
        return false;
    }
    
    public static boolean esVocal(char letra)
    {
        return(letra=='a' || letra == 'e' || letra == 'i' || letra == 'o' || letra=='u' || letra=='A' || letra=='E' || letra=='I' || letra=='O' || letra=='U' || esVocalConAcento(letra));
    }
    
    public static boolean esVocalConAcento(char letra)
    {
        return(letra=='á' || letra == 'é' || letra == 'í' || letra == 'ó' || letra=='ú' || letra=='Á' || letra=='É' || letra=='Í' || letra=='Ó' || letra=='Ú');
    }
    
}
