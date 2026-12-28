package com.mythoria.wordservice.dto;

public record MapResponse(

        Long id,
        String name,
        String description,
        String difficulty,
        String region

) {}
