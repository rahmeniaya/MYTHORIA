package com.mythoria.characterservice.controller;

import com.mythoria.characterservice.dto.CharacterRequest;
import com.mythoria.characterservice.dto.CharacterResponse;
import com.mythoria.characterservice.service.CharacterService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
public class CharacterController {

    private final CharacterService characterService;

    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    // POST /api/characters
    @PostMapping
    public ResponseEntity<CharacterResponse> createCharacter(
            @Valid @RequestBody CharacterRequest request) {

        CharacterResponse response =
                characterService.createCharacter(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET /api/characters
    @GetMapping
    public ResponseEntity<List<CharacterResponse>> getAllCharacters() {

        return ResponseEntity.ok(
                characterService.getAllCharacters()
        );
    }

    // GET /api/characters/{id}
    @GetMapping("/{id}")
    public ResponseEntity<CharacterResponse> getCharacterById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                characterService.getCharacterById(id)
        );
    }

    // GET /api/characters/player/{playerId}
    @GetMapping("/player/{playerId}")
    public ResponseEntity<List<CharacterResponse>> getCharactersByPlayer(
            @PathVariable Long playerId) {

        return ResponseEntity.ok(
                characterService.getCharactersByPlayer(playerId)
        );
    }

    // PUT /api/characters/{id}
    @PutMapping("/{id}")
    public ResponseEntity<CharacterResponse> updateCharacter(
            @PathVariable Long id,
            @Valid @RequestBody CharacterRequest request) {

        return ResponseEntity.ok(
                characterService.updateCharacter(id, request)
        );
    }

    // DELETE /api/characters/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCharacter(
            @PathVariable Long id) {

        characterService.deleteCharacter(id);

        return ResponseEntity.noContent().build();
    }
}