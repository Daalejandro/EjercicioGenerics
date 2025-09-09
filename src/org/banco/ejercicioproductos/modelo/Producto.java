package org.banco.ejercicioproductos.modelo;

import java.io.Serializable;
import java.util.Iterator;

public abstract class Producto {

    protected Integer idProductos;
    private static int ultimoId ;
    protected String nombre;
    protected Double precio;


    public Producto(String nombre, double precio) {
        this.idProductos =++ultimoId;
        this.nombre = nombre;
        this.precio = precio;
    }



    public String getNombre() {
        return this.nombre;
    }

    public Double getPrecio() {
     return this.precio;
    }

    public Integer getIdProductos() {

        return idProductos;
    }

    public void setIdProductos(Integer id) {
        this.idProductos = id;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static void setUltimoId(int ultimoId) {
        Producto.ultimoId = ultimoId;
    }


    public abstract void mostrarDetalle();

}
