package com.mythoria.wordservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "map_monster")
@Getter
@Setter
public class MapMonster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "map_id", nullable = false)
    private Long mapId;

    @Column(name = "monster_id", nullable = false)
    private Long monsterId;

    public MapMonster() {
    }

    public MapMonster(Long mapId, Long monsterId) {
        this.mapId = mapId;
        this.monsterId = monsterId;
    }
}
