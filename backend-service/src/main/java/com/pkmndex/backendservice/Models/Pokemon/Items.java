package com.pkmndex.backendservice.Models.Pokemon;

import java.util.Collection;

import com.pkmndex.backendservice.Models.Scoring.Modifier;

import lombok.Data;

@Data
public class Items {

    private Long id;
    private String name;
    private String description;
    private String category;
    private Collection<Modifier> modifiers;
    private String price;
    private String sellPrice;
    
}
