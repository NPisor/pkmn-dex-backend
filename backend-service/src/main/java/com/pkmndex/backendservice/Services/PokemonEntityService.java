package com.pkmndex.backendservice.Services;

import java.util.Collection;

import com.pkmndex.backendservice.Models.Pokemon.PokemonData;
import com.pkmndex.backendservice.Models.Pokemon.PokemonEntity;

public interface PokemonEntityService {

    PokemonEntity getPokemonById(Long id);

    PokemonEntity getPokemonByName(String name);

    Collection<PokemonEntity> getAllPokemon();

    Collection<PokemonEntity> getAllPokemonByType(String type);

    Collection<PokemonEntity> getAllPokemonByEnvironment(String environment);

    Collection<PokemonEntity> getAllPokemonByLatitudeAndLongitude(Long latitude, Long longitude);

    String savePokemon(PokemonEntity pokemonEntity);

    Collection<PokemonData> getAllByEnvironment(String environment);
    
}
