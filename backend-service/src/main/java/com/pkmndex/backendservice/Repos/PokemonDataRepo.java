package com.pkmndex.backendservice.Repos;

import java.util.Collection;
import java.util.Optional;

import org.springframework.data.repository.Repository;

import com.pkmndex.backendservice.Models.Pokemon.PokemonData;

public interface PokemonDataRepo extends Repository<PokemonData, Long>{

    Optional<Collection<PokemonData>> findAllByEnvironment(String environment);
    
}
