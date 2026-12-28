package com.mythoria.wordservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MapRequest(

        @NotBlank(message = "Map name is required")
        String name,

        String description,

        @NotNull(message = "Difficulty is required")
        String difficulty,

        @NotBlank(message = "Region is required")
        String region

) {}
