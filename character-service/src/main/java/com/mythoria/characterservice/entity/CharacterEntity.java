package com.mythoria.characterservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "charachters")
@Getter
@Setter
public class CharacterEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Enumerated(EnumType.STRING)
    private CharacterClass classType;

    private int level;

    private int health;

    private int attack;
    private int defense;

    private Long playerId;

    public CharacterEntity() {
    }
    public CharacterEntity(
            String name,
            CharacterClass classType,
            int level,
            int health,
            int attack,
            int defense,
            Long playerId) {

        this.name = name;
        this.classType = classType;
        this.level = level;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
        this.playerId = playerId;
    }
}
