package com.mythoria.characterservice.repository;

import com.mythoria.characterservice.entity.CharacterClass;
import com.mythoria.characterservice.entity.CharacterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CharacterRepository extends JpaRepository<CharacterEntity, Long> {
    List<CharacterEntity> findByPlayerId(Long playerId);
}
