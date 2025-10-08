package com.pkmndex.backendservice.Models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class MobileImageModel {

    private String imageBytes;

    @JsonCreator
    public MobileImageModel(@JsonProperty String imageBytes) {
        this.imageBytes = imageBytes;
    }

    public String getImageBytes() {
        return imageBytes;
    }

    public void setImageBytes(String imageBytes) {
        this.imageBytes = imageBytes;
    }
    
}
