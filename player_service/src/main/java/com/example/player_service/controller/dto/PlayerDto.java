package com.example.player_service.controller.dto;

import java.time.LocalDate;

public record PlayerDto(
        Long id,
        String username,
        String email,
        LocalDate registrationDate,
        Boolean status
) {
}