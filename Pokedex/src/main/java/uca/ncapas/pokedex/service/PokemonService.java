package uca.ncapas.pokedex.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uca.ncapas.pokedex.domain.enums.Type;
import uca.ncapas.pokedex.domain.enums.Zone;
import uca.ncapas.pokedex.domain.model.Pokemon;
import uca.ncapas.pokedex.repository.PokemonRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {
    private final PokemonRepository pokemonRepository;

    public List<Pokemon> pokemonByType(){
        return pokemonRepository.findAll()
                .stream()
                .filter(pokemon -> pokemon.getType() == Type.FIRE)
                .toList();
    }

    public List<Pokemon> pokemonByZone(){
        return pokemonRepository.findAll()
                .stream()
                .filter(pokemon -> pokemon.getZones().contains(Zone.SEA) )
                .toList();
    }

    public List<Pokemon> pokemonByWeakness(){
        return pokemonRepository.findAll()
                .stream()
                .filter(pokemon -> pokemon.getWeakness().contains(Type.FIRE))
                .toList();
    }
}