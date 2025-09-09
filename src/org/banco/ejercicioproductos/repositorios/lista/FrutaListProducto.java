package org.banco.ejercicioproductos.repositorios.lista;

import org.banco.ejercicioproductos.modelo.Fruta;
import org.banco.ejercicioproductos.modelo.Lacteo;
import org.banco.ejercicioproductos.repositorios.AbsBolsaProductos;

public class FrutaListProducto  extends AbsBolsaProductos<Fruta> {

    public FrutaListProducto(String nombreBolsa) {
        super(nombreBolsa);
    }

    @Override
    public void editar(Fruta fruta) {
        Fruta l = this.porId(fruta.getIdProductos());
        l.setNombre(fruta.getNombre());
        l.setPrecio(fruta.getPrecio());
        l.setPeso(fruta.getPeso());
        l.setColor(fruta.getColor());
    }

//    @Override
//    public void eliminarBolsa(int idBolsa) {
//        dataSource.removeIf(b -> getIdBolsa() == idBolsa);
//    }






}
