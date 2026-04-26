package uca.ncapas.pokedex;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import uca.ncapas.pokedex.service.PokemonService;


@SpringBootApplication
@RequiredArgsConstructor
public class PokedexApplication implements CommandLineRunner {

    private final PokemonService pokemonService;

    public static void main(String[] args) {
        SpringApplication.run(PokedexApplication.class, args);
    }

    @Override
    public void run(String... args){

        System.out.println("=== POKEMON BY ZONE (SEA) ===");
        pokemonService.pokemonByZone()
                .forEach(System.out::println);

        System.out.println("\n=== POKEMON BY WEAKNESS (FIRE) ===");
        pokemonService.pokemonByWeakness()
                .forEach(System.out::println);

    }

}
