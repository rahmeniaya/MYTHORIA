package com.mythoria.wordservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "maps")
@Getter
@Setter
public class MapEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    private String difficulty;

    private String region;

    public MapEntity() {
    }

    public MapEntity(String name, String description, String difficulty, String region) {
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.region = region;
    }
}
