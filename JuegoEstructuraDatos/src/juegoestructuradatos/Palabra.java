/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package juegoestructuradatos;

import java.util.Random;

/**
 *
 * @author Isaac
 */
public class Palabra {
    static String [] listaPalabra = {"Casa","Carro","Chango","Hipopotamo","Rinoceronte",
    "Sifilis", "Edificio","Libreta", "Collar", "Valla", "Baya", "Avión", "Árbol",
    "Ardilla", "Bucear", "Barbaro", "Barco", "Buey", "Dedo", "Dado", "Dragon", 
    "Disco", "Elefante", "Espacio", "Esquiar", "Evolución", "Fácil","Fabrica",
    "Fotografía", "Fotosíntesis","Gastronomía","Gaseoso","Garganta", "Geografía",
    "Hábitat","Humildad", "Habilidad", "Hospedaje", "Jarabe", "Jarra", "Jabón",
    "Juego", "Jugo", "Kilo", "Kayak", "Lluvia", "Lamina", "Lección", "Laberinto",
    "Obra", "Obsequio", "Observar", "Pala", "Primo", "Polo", "Paraguas","Pingüino",
    "Ramo", "Reloj", "Rastrillo","Ropa","Roca", "Sol","Salud","Suelo","Silla",
    "Tabla","Tarea","Té","Torta", "Urbano", "Utensilio", "Útil","Vaca","Vacío",
    "Variable", "Yoga","Yoyo","Zapato","Zafiro","Zanahoria"};
    
    public static String nextPalabra(){
        Random azar = new Random();
        return listaPalabra[azar.nextInt(listaPalabra.length)];
    }
    
    //Método para crear las palabras incompletas.
    public static StringBuilder palabraIncompleta(String palabra)
    {
        Random azar = new Random();
        StringBuilder incompleta = new StringBuilder(palabra);
        
        //Determina al azar, cuantas letras se le van a quitar a la palabra
        int n = azar.nextInt(2)+1;
        
        //Le quita una letra o dos dependiendo del int random n
        for(int i = 0; i<n; i++){
            //Asigna un guión bajo en un indice aleatorio
            incompleta.setCharAt(azar.nextInt(incompleta.length()), '_');
        }
        
        return incompleta;

    }
    
    public static boolean comparar(StringBuilder a, StringBuilder b)
    {
        if(a.length() == b.length()){
            for(int i = 0; i<a.length(); i++){
                if(a.charAt(i) != b.charAt(i))
                    return false;
            }
        }else{
        return false;}
        
        return true;
    }
    
}
