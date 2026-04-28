package uca.ncapas.hyrulekingdom.common;

import org.springframework.stereotype.Component;
import uca.ncapas.hyrulekingdom.domain.enums.Category;
import uca.ncapas.hyrulekingdom.domain.enums.Effect;
import uca.ncapas.hyrulekingdom.domain.enums.Rarity;
import uca.ncapas.hyrulekingdom.domain.model.Material;

import java.util.ArrayList;
import java.util.List;

@Component
public class ListaMateriales {
    private final List<Material> materials;

    public ListaMateriales(){
        this.materials = new ArrayList<>();

        this.materials.add(Material.builder()
                .name("Ámbar Rojo")
                .category(Category.MINERAL)
                .effect(Effect.DEFENSE)
                .price(30)
                .location("Cordillera de Hebra")
                .rarity(Rarity.RARE)
                .build());

        this.materials.add(Material.builder()
                .name("Ala de Keese")
                .category(Category.MONSTERPART)
                .effect(Effect.STEALTH)
                .price(15)
                .location("Volcán de Eldin")
                .rarity(Rarity.COMMON)
                .build());

        this.materials.add(Material.builder()
                .name("Pimienta Ardiente")
                .category(Category.PLANT)
                .effect(Effect.ATTACK)
                .price(10)
                .location("Cordillera de Hebra")
                .rarity(Rarity.COMMON)
                .build());

        this.materials.add(Material.builder()
                .name("Trufa Vivaz")
                .category(Category.FOOD)
                .effect(Effect.HEARTS)
                .price(45)
                .location("Bosque Kolog")
                .rarity(Rarity.UNCOMMON)
                .build());

        this.materials.add(Material.builder()
                .name("Diamante")
                .category(Category.MINERAL)
                .effect(Effect.DEFENSE)
                .price(500)
                .location("Montaña de la Muerte")
                .rarity(Rarity.LEGENDARY)
                .build());

        this.materials.add(Material.builder()
                .name("Cola de Lizalfos")
                .category(Category.MONSTERPART)
                .effect(Effect.STAMINA)
                .price(80)
                .location("Desierto Gerudo")
                .rarity(Rarity.RARE)
                .build());

        this.materials.add(Material.builder()
                .name("Flor Sigilosa")
                .category(Category.PLANT)
                .effect(Effect.STEALTH)
                .price(25)
                .location("Bosque Kolog")
                .rarity(Rarity.UNCOMMON)
                .build());

        this.materials.add(Material.builder()
                .name("Cuerno de Dragón")
                .category(Category.MONSTERPART)
                .effect(Effect.ATTACK)
                .price(700)
                .location("Monte Lanayru")
                .rarity(Rarity.LEGENDARY)
                .build());
    }

    public List<Material> getMaterials() {
        return materials;
    }
}
