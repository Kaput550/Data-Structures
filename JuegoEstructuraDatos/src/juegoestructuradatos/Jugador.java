/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package juegoestructuradatos;

/**
 *
 * @author Isaac
 */
public class Jugador {
    private String nombre;
    private int vidas;
    private boolean activo;
    Jugador(){
        nombre = "";
        vidas = 0;
    }
    
    Jugador(String nom, int vid){
        nombre = nom;
        vidas = vid;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }
    
    public boolean getActivo() {
        return activo;
    }

    public void setActivo(int vidas) {
        this.activo = activo;
    }
    
}
