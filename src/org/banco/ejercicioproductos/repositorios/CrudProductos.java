package org.banco.ejercicioproductos.repositorios;

import java.util.List;

public interface CrudProductos <T>{

        List<T> listar();
        T porId(Integer id);
        void crear(T t);
        void editar(T t);
        void eliminar(Integer id);



}
