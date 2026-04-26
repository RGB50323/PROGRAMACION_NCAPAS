package uca.ncapas.actividadguiada.repositories;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import uca.ncapas.actividadguiada.common.ListaProductos;
import uca.ncapas.actividadguiada.domain.model.Producto;

import java.util.List;

    @Repository
    @RequiredArgsConstructor
    public class ProductoRepository {
        private final ListaProductos listaProductos;

        public List<Producto> findAll(){
            return listaProductos.getProducts();
        }

    }

