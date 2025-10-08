package com.pkmndex.backendservice.Controllers;

import java.io.IOException;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.pkmndex.backendservice.Models.GPTRequest;
import com.pkmndex.backendservice.Models.MobileImageModel;
import com.pkmndex.backendservice.Services.PokemonEntityService;
import com.pkmndex.backendservice.Models.Pokemon.PokemonData;

@RestController
public class GPTController {

    @Autowired
    private PokemonEntityService pokemonEntityService;

    @PostMapping("/gpt/locate")
    public Collection<Long> locateUserEnvironment(@RequestBody MobileImageModel imageModel) throws IOException {
        
        GPTRequest gptRequest = new GPTRequest();
        
        return pokemonEntityService.getAllByEnvironment(gptRequest.sendRequest(imageModel.getImageBytes())).stream().map(PokemonData::getId).toList();

    }
    
}
