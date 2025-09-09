package org.banco.ejercicioproductos.repositorios;

import org.banco.ejercicioproductos.modelo.Lacteo;
import org.banco.ejercicioproductos.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public abstract class AbsBolsaProductos<T extends Producto> implements CrudContadorProducto<T> {


    private int max = 5;
    protected List<T> dataSource;
    private String nombreBolsaa;
    private int idBolsa;
    private static int  ultimoidbolsa;

    public String getNombreBolsa() {
        return this.nombreBolsaa;
    }

    public int getIdBolsa() {
        return this.idBolsa;
    }

    public AbsBolsaProductos(String nombreBolsa) {

        this.dataSource = new ArrayList<T>();
        this.nombreBolsaa = nombreBolsa;
        this.idBolsa = ++ultimoidbolsa;
    }

    @Override
    public List<T> listar() {
        if (!dataSource.isEmpty()) {
            System.out.println("Bolsa: " + getNombreBolsa()+ "| ID: " + idBolsa);
        }
        for(T p:dataSource){
          p.mostrarDetalle();
        }
        return dataSource;
    }

    @Override
    public T porId(Integer id) {
        T resultado = null;
        for (T prod : dataSource) {
            if (prod.getIdProductos() != null && prod.getIdProductos().equals(id)) {
                resultado = prod;
                break;
            }
        }
        return resultado;
    }

    @Override
    public void crear(T t) {
        if(this.dataSource.size() < max){
            this.dataSource.add(t);
        }else
        {
            throw new RuntimeException("No hay mas espacio");

        }

    }

    @Override
    public void eliminar(Integer id) {
        this.dataSource.remove(this.porId(id));
    }


    @Override
    public double totalBolsas(){
        double total = 0;
        for (T prod : this.dataSource) {
            total += prod.getPrecio();
        }
        return total;
    }


    @Override
    public void eliminarBolsa(int idBolsa) {
        dataSource.removeIf(b -> getIdBolsa() == idBolsa);
    }




}




