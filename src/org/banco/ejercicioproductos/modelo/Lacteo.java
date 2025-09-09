package org.banco.ejercicioproductos.modelo;

public class Lacteo extends Producto {

    private int cantidad;
    private int proteinas;


    public Lacteo(String nombre, double precio, int cantidad, int proteinas) {
        super(nombre, precio);
        this.cantidad = cantidad;
        this.proteinas = proteinas;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getProteinas() {
        return proteinas;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setProteinas(int proteinas) {
        this.proteinas = proteinas;
    }


    @Override
    public void mostrarDetalle() {
        System.out.println("Lácteo -> ID: " + getIdProductos() +
                " | Nombre: " + getNombre() +
                " | Precio: " + getPrecio() +
                " | Cantidad: " + getCantidad() +
                " | Proteínas: " + getProteinas());
    }




}
