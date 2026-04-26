package uca.ncapas.hyrulekingdom;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import uca.ncapas.hyrulekingdom.service.MaterialService;

@SpringBootApplication
@RequiredArgsConstructor
public class HyruleKingdomApplication implements CommandLineRunner {

    private final MaterialService materialService;

    public static void main(String[] args) {
        SpringApplication.run(HyruleKingdomApplication.class, args);
    }

    @Override
    public void run(String... args){

        materialService.materialsByPrice().forEach(material ->
                System.out.println("[HYRULE-DB] Nombre: " + material.getName()
                        + " | Categoría: " + material.getCategory()
                        + " | Precio: " + material.getPrice() + " Rupias")
        );

        System.out.println("\nMaterial más caro: " + materialService.getExpensive());
        System.out.println("\nMateriales legendarios: " + materialService.getLegendaryMaterial());
        System.out.println("\nUbicaciones únicas: " + materialService.getDistinctLocations());
    }
}
