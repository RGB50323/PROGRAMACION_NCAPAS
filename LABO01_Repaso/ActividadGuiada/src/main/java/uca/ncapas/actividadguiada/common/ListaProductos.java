package uca.ncapas.actividadguiada.common;

import org.springframework.stereotype.Component;
import uca.ncapas.actividadguiada.domain.model.Producto;

import java.util.ArrayList;
import java.util.List;

@Component
public class ListaProductos {
    private final List<Producto> products;

    public ListaProductos() {
        this.products = new ArrayList<>();

        this.products.add(Producto.builder()
                .id(1L)
                .name("Laptop")
                .price(850.50)
                .build());

        this.products.add(Producto.builder()
                .id(2L)
                .name("Mouse")
                .price(19.99)
                .build());

        this.products.add(Producto.builder()
                .id(3L)
                .name("Teclado")
                .price(45.00)
                .build());

        this.products.add(Producto.builder()
                .id(4L)
                .name("Monitor")
                .price(199.90)
                .build());
    }

    public List<Producto> getProducts() {
        return products;
    }
}