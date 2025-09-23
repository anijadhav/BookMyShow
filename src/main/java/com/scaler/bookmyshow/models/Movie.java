package com.scaler.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Movie extends BaseModel{
    private String name;
    @ManyToMany
    private List<Actor> actors;
    @ElementCollection
    @Enumerated(EnumType.ORDINAL)
    private List<Feature> moviewFeatures;
    @ElementCollection
    @Enumerated(EnumType.ORDINAL)
    private List<Genre> genres;
}
