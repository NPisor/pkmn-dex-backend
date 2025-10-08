package com.pkmndex.backendservice.Repos;

import java.util.Collection;
import java.util.Optional;

import org.springframework.data.repository.Repository;

import com.pkmndex.backendservice.Models.Pokemon.PokemonEntity;

public interface PokemonEntityRepo extends Repository<PokemonEntity, Long>{

    Optional<PokemonEntity> findById(Long id);

    Optional<Collection<PokemonEntity>> findAll();

    Optional<PokemonEntity> findByName(String name);

    Optional<Collection<PokemonEntity>> findAllByEnvironment(String environment);

    Optional<Collection<PokemonEntity>> findAllByType(String type);

    Optional<Collection<PokemonEntity>> findAllByLatitudeAndLongitude(Long latitude, Long longitude);

    void save(PokemonEntity pokemonEntity);
    
}
