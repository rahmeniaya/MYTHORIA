package com.mythoria.wordservice.service;

import com.mythoria.wordservice.dto.MapRequest;
import com.mythoria.wordservice.dto.MapResponse;
import com.mythoria.wordservice.entity.MapEntity;
import com.mythoria.wordservice.exception.MapNotFoundException;
import com.mythoria.wordservice.repository.MapRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MapService {

    private final MapRepository mapRepository;

    public MapService(MapRepository mapRepository) {
        this.mapRepository = mapRepository;
    }

    private MapResponse toResponse(MapEntity map) {
        return new MapResponse(
                map.getId(),
                map.getName(),
                map.getDescription(),
                map.getDifficulty(),
                map.getRegion()
        );
    }

    public MapResponse createMap(MapRequest request) {
        MapEntity map = new MapEntity(
                request.name(),
                request.description(),
                request.difficulty(),
                request.region()
        );
        MapEntity saved = mapRepository.save(map);
        return toResponse(saved);
    }

    public List<MapResponse> getAllMaps() {
        return mapRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public MapResponse getMapById(Long id) {
        MapEntity map = mapRepository.findById(id)
                .orElseThrow(() -> new MapNotFoundException(id));
        return toResponse(map);
    }

    @Transactional
    public MapResponse updateMap(Long id, MapRequest request) {
        MapEntity map = mapRepository.findById(id)
                .orElseThrow(() -> new MapNotFoundException(id));

        map.setName(request.name());
        map.setDescription(request.description());
        map.setDifficulty(request.difficulty());
        map.setRegion(request.region());

        MapEntity updated = mapRepository.save(map);
        return toResponse(updated);
    }

    public void deleteMap(Long id) {
        MapEntity map = mapRepository.findById(id)
                .orElseThrow(() -> new MapNotFoundException(id));
        mapRepository.delete(map);
    }
}
