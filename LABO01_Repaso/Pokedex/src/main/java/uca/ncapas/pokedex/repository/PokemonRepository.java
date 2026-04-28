package uca.ncapas.pokedex.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import uca.ncapas.pokedex.common.ListaPokemon;
import uca.ncapas.pokedex.domain.model.Pokemon;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PokemonRepository {

    private final ListaPokemon listaPokemon;

   public List<Pokemon> findAll(){
       return listaPokemon.getPokemones();
   }

}
