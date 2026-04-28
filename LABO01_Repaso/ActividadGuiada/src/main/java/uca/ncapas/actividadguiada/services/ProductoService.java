package uca.ncapas.actividadguiada.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uca.ncapas.actividadguiada.domain.model.Producto;
import uca.ncapas.actividadguiada.repositories.ProductoRepository;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepository;

    public List<Producto> getAllProductos(){
        return productoRepository.findAll();
    }
}
