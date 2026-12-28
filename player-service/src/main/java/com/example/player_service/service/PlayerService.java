package com.example.player_service.service;

import com.example.player_service.controller.dto.PlayerDto;
import com.example.player_service.entity.Player;
import com.example.player_service.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository repository;

    public List<PlayerDto> findAll() {
        return repository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public PlayerDto findById(Long id) {
        return toDto(getPlayer(id));
    }

    public PlayerDto create(PlayerDto dto) {
        Player player = new Player();
        copyFields(dto, player);
        return toDto(repository.save(player));
    }

    public PlayerDto update(Long id, PlayerDto dto) {

        Player player = getPlayer(id);

        if (dto.username() != null &&
                !dto.username().equals(player.getUsername())) {
            player.setUsername(dto.username());
        }

        if (dto.email() != null &&
                !dto.email().equals(player.getEmail())) {
            player.setEmail(dto.email());
        }

        if (dto.registrationDate() != null &&
                !dto.registrationDate().equals(player.getRegistrationDate())) {
            player.setRegistrationDate(dto.registrationDate());
        }

        if (dto.status() != null &&
                !dto.status().equals(player.getStatus())) {
            player.setStatus(dto.status());
        }

        return toDto(repository.save(player));
    }

    public void delete(Long id) {
        repository.delete(getPlayer(id));
    }

    private Player getPlayer(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Joueur introuvable : " + id));
    }

    private void copyFields(PlayerDto dto, Player player) {
        player.setUsername(dto.username());
        player.setEmail(dto.email());
        player.setRegistrationDate(dto.registrationDate());
        player.setStatus(dto.status());
    }

    private PlayerDto toDto(Player player) {
        return new PlayerDto(
                player.getId(),
                player.getUsername(),
                player.getEmail(),
                player.getRegistrationDate(),
                player.isStatus()
        );
    }
}