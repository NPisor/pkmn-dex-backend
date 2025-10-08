package com.pkmndex.backendservice.Models.Pokemon;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pokemon_data")
public class PokemonData {

    @Id
    @GeneratedValue(generator = "Incremental")
    @GenericGenerator(
        name = "Incremental",
        strategy = "org.hibernate.id.IncrementGenerator")
    private Long id;
    
    @Column
    private String name;

    @Column
    private String type;

    @Column
    private String description;

    @Column
    private String height;

    @Column
    private String weight;

    @Column
    private String ability;

    @Column
    private String environment;
    
}
