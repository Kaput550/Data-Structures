/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edappclasepila;

/**
 *
 * @author Isaac
 */
public class Cola {
    int [] vec;
    int p, u;
    
    Cola(int tam)
    {
        vec = new int [tam];
        p = u = -1;
    }
    
    public boolean estaLlena()
    {
        if(u >= vec.length-1)
            return true;
        return false;
    }
    
    public boolean estaVacia()
    {
        if(p == -1)
            return true;
        return false;
    }
    
    public void agregar(int valor)
    {
        if(!estaLlena())
        {
            vec[++u] = valor;
            if(u == 0)
                p = 0;
        }
    }
    
    public void extraer()
    {
        if(!estaVacia())
        {
            System.out.println("Eliminado("+p+"): "+vec[p]);
            if(u == p){
                u = p = -1;
            }else{
                p++;
            }
            
        }
    }
}
