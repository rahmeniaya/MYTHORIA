package com.mythoria.wordservice.repository;

import com.mythoria.wordservice.entity.MapEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MapRepository extends JpaRepository<MapEntity, Long> {
    List<MapEntity> findByRegion(String region);
    List<MapEntity> findByDifficulty(String difficulty);
}
