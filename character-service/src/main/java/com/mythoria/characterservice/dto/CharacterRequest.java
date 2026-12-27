package com.mythoria.characterservice.dto;

import com.mythoria.characterservice.entity.CharacterClass;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CharacterRequest(

        @NotBlank(message = "Character name is required")
        String name,

        @NotNull(message = "Character class is required")
        CharacterClass classType,

        @Min(value = 1, message = "Level must be at least 1")
        int level,

        @Min(value = 1, message = "Health must be positive")
        int health,

        @Min(value = 0, message = "Attack cannot be negative")
        int attack,

        @Min(value = 0, message = "Defense cannot be negative")
        int defense,

        @NotNull(message = "Player ID is required")
        Long playerId

) {}