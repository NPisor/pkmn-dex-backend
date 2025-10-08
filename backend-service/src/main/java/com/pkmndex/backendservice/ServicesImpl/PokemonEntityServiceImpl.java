package com.pkmndex.backendservice.ServicesImpl;

import java.util.ArrayList;
import java.util.Collection;

import org.hibernate.mapping.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.pkmndex.backendservice.Models.Pokemon.PokemonData;
import com.pkmndex.backendservice.Models.Pokemon.PokemonEntity;
import com.pkmndex.backendservice.Repos.PokemonDataRepo;
import com.pkmndex.backendservice.Repos.PokemonEntityRepo;
import com.pkmndex.backendservice.Services.PokemonEntityService;

@Component
public class PokemonEntityServiceImpl implements PokemonEntityService{

    @Autowired
    private PokemonEntityRepo pokemonEntityRepo;    

    @Autowired
    private PokemonDataRepo pokemonDataRepo;

    @Override
    public PokemonEntity getPokemonById(Long id) {
        return pokemonEntityRepo.findById(id).orElse(null);
    }

    @Override
    public PokemonEntity getPokemonByName(String name) {
        return pokemonEntityRepo.findByName(name).orElse(null);
    }

    @Override
    public Collection<PokemonEntity> getAllPokemon() {
        return pokemonEntityRepo.findAll().orElse(null);
    }

    @Override
    public Collection<PokemonEntity> getAllPokemonByType(String type) {
        return pokemonEntityRepo.findAllByType(type).orElse(null);
    }

    @Override
    public Collection<PokemonEntity> getAllPokemonByEnvironment(String environment) {
        return pokemonEntityRepo.findAllByEnvironment(environment).orElse(null);
    }

    @Override
    public Collection<PokemonEntity> getAllPokemonByLatitudeAndLongitude(Long latitude, Long longitude) {
        ArrayList<PokemonEntity> nearbyPokemon = new ArrayList<PokemonEntity>();
        Collection<PokemonEntity> pokemon = pokemonEntityRepo.findAll().orElse(null);
        pokemon.stream().forEach(e -> {
            if (e.getLatitude() != null && e.getLongitude() != null) {
                if (isWithinDistance(e.getLatitude(), e.getLongitude(), latitude, longitude, 20)) {
                    nearbyPokemon.add(e);
                }  
            }     
        });

        return nearbyPokemon;
    }

    private static final int EARTH_RADIUS_METERS = 6371000; // Radius of the earth in meters

    public static double calculateDistanceInMeters(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double originLat = Math.toRadians(lat1);
        double destinationLat = Math.toRadians(lat2);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.sin(dLon / 2) * Math.sin(dLon / 2) * Math.cos(originLat) * Math.cos(destinationLat);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_METERS * c; // Distance in meters
    }

    public static boolean isWithinDistance(double lat1, double lon1, double lat2, double lon2, double thresholdMeters) {
        return calculateDistanceInMeters(lat1, lon1, lat2, lon2) <= thresholdMeters;
    }

    @Override
    public String savePokemon(PokemonEntity pokemonEntity) {
        pokemonEntityRepo.save(pokemonEntity);
        return "Pokemon saved successfully with Anchor Id: " + pokemonEntity.getAnchorId();
    }

    @Override
    public Collection<PokemonData> getAllByEnvironment(String environment) {
        return pokemonDataRepo.findAllByEnvironment(environment).orElse(null);
    }
    
}
