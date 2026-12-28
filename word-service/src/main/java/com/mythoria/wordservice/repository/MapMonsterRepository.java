package com.mythoria.wordservice.repository;

import com.mythoria.wordservice.entity.MapMonster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MapMonsterRepository extends JpaRepository<MapMonster, Long> {
    List<MapMonster> findByMapId(Long mapId);
    List<MapMonster> findByMonsterId(Long monsterId);
}
