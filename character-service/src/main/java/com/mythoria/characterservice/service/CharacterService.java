package com.mythoria.characterservice.service;

import com.mythoria.characterservice.client.PlayerClient;
import com.mythoria.characterservice.dto.CharacterRequest;
import com.mythoria.characterservice.dto.CharacterResponse;
import com.mythoria.characterservice.entity.CharacterEntity;
import com.mythoria.characterservice.exception.CharacterNotFoundException;
import com.mythoria.characterservice.exception.PlayerNotFoundException;
import com.mythoria.characterservice.exception.PlayerServiceUnavailableException;
import com.mythoria.characterservice.repository.CharacterRepository;

import feign.FeignException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CharacterService {

    private final CharacterRepository characterRepository;
    private final PlayerClient playerClient;

    public CharacterService(
            CharacterRepository characterRepository,
            PlayerClient playerClient) {

        this.characterRepository = characterRepository;
        this.playerClient = playerClient;
    }

    // Vérifier que le joueur existe dans Player Service
    private void verifyPlayer(Long playerId) {

        try {
            playerClient.getPlayerById(playerId);

        } catch (FeignException.NotFound e) {
            throw new PlayerNotFoundException(playerId);

        } catch (FeignException e) {
            throw new PlayerServiceUnavailableException();
        }
    }

    // Convertir une entité en réponse DTO
    private CharacterResponse toResponse(CharacterEntity character) {

        return new CharacterResponse(
                character.getId(),
                character.getName(),
                character.getClassType(),
                character.getLevel(),
                character.getHealth(),
                character.getAttack(),
                character.getDefense(),
                character.getPlayerId()
        );
    }

    // Créer un personnage
    public CharacterResponse createCharacter(CharacterRequest request) {

        verifyPlayer(request.playerId());

        CharacterEntity character = new CharacterEntity(
                request.name(),
                request.classType(),
                request.level(),
                request.health(),
                request.attack(),
                request.defense(),
                request.playerId()
        );

        CharacterEntity saved = characterRepository.save(character);

        return toResponse(saved);
    }

    // Récupérer tous les personnages
    public List<CharacterResponse> getAllCharacters() {

        return characterRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Récupérer un personnage par ID
    public CharacterResponse getCharacterById(Long id) {

        CharacterEntity character = characterRepository.findById(id)
                .orElseThrow(() -> new CharacterNotFoundException(id));

        return toResponse(character);
    }

    // Récupérer les personnages d'un joueur
    public List<CharacterResponse> getCharactersByPlayer(Long playerId) {

        return characterRepository.findByPlayerId(playerId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Modifier un personnage
    @Transactional
    public CharacterResponse updateCharacter(
            Long id,
            CharacterRequest request) {

        CharacterEntity character = characterRepository.findById(id)
                .orElseThrow(() -> new CharacterNotFoundException(id));

        verifyPlayer(request.playerId());

        character.setName(request.name());
        character.setClassType(request.classType());
        character.setLevel(request.level());
        character.setHealth(request.health());
        character.setAttack(request.attack());
        character.setDefense(request.defense());
        character.setPlayerId(request.playerId());

        CharacterEntity updated = characterRepository.save(character);

        return toResponse(updated);
    }

    // Supprimer un personnage
    public void deleteCharacter(Long id) {

        CharacterEntity character = characterRepository.findById(id)
                .orElseThrow(() -> new CharacterNotFoundException(id));

        characterRepository.delete(character);
    }
}