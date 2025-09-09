package org.banco.ejercicioproductos;

import org.banco.ejercicioproductos.modelo.Fruta;
import org.banco.ejercicioproductos.modelo.Lacteo;
import org.banco.ejercicioproductos.repositorios.CrudContadorProducto;
import org.banco.ejercicioproductos.repositorios.CrudProductos;
import org.banco.ejercicioproductos.repositorios.lista.FrutaListProducto;
import org.banco.ejercicioproductos.repositorios.lista.LacteoListProducto;

public class EjemploProductos {
    public static void main(String[] args) {

       //Creando bolsa con productos
        CrudContadorProducto<Lacteo> bolsa1 = new LacteoListProducto("Bolsa de lacteos");
        bolsa1.crear(new Lacteo("Queso",200,2,41));
        bolsa1.crear(new Lacteo("Crema",200,2,41));
        bolsa1.crear(new Lacteo("Requezon",200,2,41));
//        bolsa1.crear(new Lacteo("www",200,2,41));
//        bolsa1.crear(new Lacteo("www",200,2,41));
//        bolsa1.crear(new Lacteo("www",200,2,41));
//        bolsa1.crear(new Lacteo("www",200,2,41));

        // Imprimiendo la bolsa de productos
        System.out.println("===== Listando Bolsa =====");
        var lacteos = bolsa1.listar();

        //Editando la bolsa de productos
        System.out.println("===== Edi Bolsa =====");
        Lacteo lac1Actualizar = new Lacteo("Leche",200,2,41);
        lac1Actualizar.setIdProductos(1);
        bolsa1.editar(lac1Actualizar);

        lacteos = bolsa1.listar();


        //Eliminando de la bolsa de productos
        System.out.println("===== Eliminar Bolsa =====");
        bolsa1.eliminar(3);
        lacteos = bolsa1.listar();

        System.out.println("===== Eliminar Bolsa completa =====");
        bolsa1.eliminarBolsa(1);
        lacteos = bolsa1.listar();


        System.out.println("");

        CrudContadorProducto<Fruta> bolsa2 = new FrutaListProducto("Bolsa de frutas");
        bolsa2.crear(new Fruta("Pera",20.2,2,"Verde"));
        bolsa2.crear(new Fruta("Manzana",10.2,3,"Rojo"));
        bolsa2.crear(new Fruta("Guineo",5.3,1,"Amarillo"));
        var frutas = bolsa2.listar();

        System.out.printf("Total a pagar de productos de la bolsa : $%.2f%n", bolsa2.totalBolsas());

        System.out.println("===== Eliminar Bolsa completa =====");
        bolsa2.eliminarBolsa(2);
        frutas = bolsa2.listar();



    }

}
