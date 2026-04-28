package uca.ncapas.pokedex.common;

import org.springframework.stereotype.Component;
import uca.ncapas.pokedex.domain.enums.Region;
import uca.ncapas.pokedex.domain.enums.Type;
import uca.ncapas.pokedex.domain.enums.Zone;
import uca.ncapas.pokedex.domain.model.Pokemon;

import java.util.ArrayList;
import java.util.List;

@Component
public class ListaPokemon {

    private final List<Pokemon> pokemones;

    public ListaPokemon() {
        this.pokemones = new ArrayList<>();

        this.pokemones.add(Pokemon.builder()
                .name("Pikachu")
                .type(Type.ELECTRIC)
                .weakness(List.of(Type.ELECTRIC))
                .zones(List.of(Zone.FOREST, Zone.GRASS))
                .region(Region.KANTO)
                .build());

        this.pokemones.add(Pokemon.builder()
                .name("Squirtle")
                .type(Type.WATER)
                .weakness(List.of(Type.ELECTRIC, Type.GRASS))
                .zones(List.of(Zone.LAKE, Zone.SEA))
                .region(Region.KANTO)
                .build());

        this.pokemones.add(Pokemon.builder()
                .name("Bulbasaur")
                .type(Type.GRASS)
                .weakness(List.of(Type.FIRE, Type.POISON))
                .zones(List.of(Zone.FOREST, Zone.GRASS))
                .region(Region.KANTO)
                .build());

        this.pokemones.add(Pokemon.builder()
                .name("Gyarados")
                .type(Type.WATER)
                .weakness(List.of(Type.ELECTRIC))
                .zones(List.of(Zone.LAKE, Zone.SEA))
                .region(Region.JOHTO)
                .build());

        this.pokemones.add(Pokemon.builder()
                .name("CHARMANDER")
                .type(Type.FIRE)
                .weakness(List.of(Type.WATER))
                .zones(List.of(Zone.CAVE, Zone.FOREST))
                .region(Region.KANTO)
                .build());

    }

    public List<Pokemon> getPokemones() {
        return pokemones;
    }
}