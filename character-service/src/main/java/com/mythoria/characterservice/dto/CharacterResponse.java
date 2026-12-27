package com.mythoria.characterservice.dto;

import com.mythoria.characterservice.entity.CharacterClass;

public record CharacterResponse(
        Long id,
        String name,
        CharacterClass classType,
        int level,
        int health,
        int attack,
        int defense,
        Long playerId
) {}