package org.banco.ejercicioproductos.repositorios.lista;

import org.banco.ejercicioproductos.modelo.Lacteo;
import org.banco.ejercicioproductos.repositorios.AbsBolsaProductos;

import java.util.ArrayList;

public class LacteoListProducto extends AbsBolsaProductos<Lacteo> {

    public LacteoListProducto(String nombreBolsa) {
        super(nombreBolsa);
    }

//    @Override
//    public void crear(Lacteo cliente) {
//
//        this.dataSource.add(cliente);
//    }

    @Override
    public void editar(Lacteo lacteo) {
        Lacteo l = this.porId(lacteo.getIdProductos());
        l.setNombre(lacteo.getNombre());
        l.setPrecio(lacteo.getPrecio());
        l.setCantidad(lacteo.getCantidad());
        l.setProteinas(lacteo.getProteinas());
    }






}
