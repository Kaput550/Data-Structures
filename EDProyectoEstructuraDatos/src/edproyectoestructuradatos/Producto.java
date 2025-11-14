/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edproyectoestructuradatos;

/**
 *
 * @author Isaac
 */
public class Producto {
    private int clave;
    private String producto;
    private double precio;

    public Producto(int clave, String producto, double precio) {
        this.clave = clave;
        this.producto = producto;
        this.precio = precio;
    }

    public int getClave() {
        return clave;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    
}
