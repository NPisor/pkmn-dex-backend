package com.pkmndex.backendservice.Controllers;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

import org.apache.tomcat.util.json.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.io.CharacterEscapes;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pkmndex.backendservice.Models.Pokemon.PokemonEntity;
import com.pkmndex.backendservice.Services.PokemonEntityService;

@RestController
public class PokemonEntityController {

    @Autowired
    private PokemonEntityService pokemonEntityService;

    @GetMapping("/pokemon")
    public String getAllPokemon() {
        return pokemonEntityService.getAllPokemon().toString();
    }

    @GetMapping("/pokemon/id")
    public String getPokemonById(@RequestParam Long id) {
        return pokemonEntityService.getPokemonById(id).toString();
    }

    @GetMapping("/pokemon/name")
    public String getPokemonByName(@RequestParam String name) {
        return pokemonEntityService.getPokemonByName(name).toString();
    }

    @GetMapping("/pokemon/type")
    public String getAllPokemonByType(@RequestParam String type) {
        return pokemonEntityService.getAllPokemonByType(type).toString();
    }

    @GetMapping("/pokemon/nearby")
    public String getAllPokemonByLatitudeAndLongitude(@RequestParam Long latitude, @RequestParam Long longitude) {
        return pokemonEntityService.getAllPokemonByLatitudeAndLongitude(latitude, longitude).toString();
    }

    @GetMapping("/pokemon/environment")
    public String getAllPokemonByEnvironment(@RequestParam String environment) {
        return pokemonEntityService.getAllPokemonByEnvironment(environment).toString();
    }

    @PostMapping("/pokemon/save")
    public String savePokemon(@RequestBody String pokemonEntity) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        PokemonEntity pokemon = mapper.readValue(pokemonEntity.getBytes(), PokemonEntity.class);
        pokemonEntityService.savePokemon(pokemon);

        return "Saved Pokemon with IDs: " + pokemon.getId();
    }
    
}
