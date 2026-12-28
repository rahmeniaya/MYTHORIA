package com.example.player_service.controller;


import com.example.player_service.controller.dto.PlayerDto;
import com.example.player_service.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService service;

    @GetMapping("all")
    public List<PlayerDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/player/{id}")
    public PlayerDto findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping("/add")
    public ResponseEntity<PlayerDto> create(@RequestBody PlayerDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }

    @PutMapping("/update/{id}")
    public PlayerDto update(@PathVariable Long id,
                            @RequestBody PlayerDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}