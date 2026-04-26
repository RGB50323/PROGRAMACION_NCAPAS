package uca.ncapas.actividadguiada;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import uca.ncapas.actividadguiada.services.ProductoService;

@SpringBootApplication
public class ActividadGuiadaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ActividadGuiadaApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(ProductoService productoService){
        return args -> {
            System.out.println("=== INICIANDO APP ===");
            productoService.getAllProductos().forEach(producto -> {
                System.out.println(producto.getName() + " - $" + producto.getPrice());
            });
        };
    }
}
