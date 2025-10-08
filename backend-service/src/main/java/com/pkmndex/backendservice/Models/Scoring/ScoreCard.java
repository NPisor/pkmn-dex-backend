package com.pkmndex.backendservice.Models.Scoring;

import java.util.Collection;

import lombok.Data;

@Data
public class ScoreCard {
    
    private Long id;
    private Long baseScore;
    private Collection<Modifier> modifiers;
    private Long finalScore;
}
