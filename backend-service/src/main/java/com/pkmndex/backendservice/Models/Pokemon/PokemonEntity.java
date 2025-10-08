package com.pkmndex.backendservice.Models.Pokemon;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pokemon")
public class PokemonEntity {

    @Id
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

    @Column
    private String anchorId;

    @Column
    private Long latitude;

    @Column
    private Long longitude;
    
}
