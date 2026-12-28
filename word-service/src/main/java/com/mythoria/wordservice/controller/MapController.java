package com.mythoria.wordservice.controller;

import com.mythoria.wordservice.dto.MapRequest;
import com.mythoria.wordservice.dto.MapResponse;
import com.mythoria.wordservice.service.MapService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maps")
public class MapController {

    private final MapService mapService;

    public MapController(MapService mapService) {
        this.mapService = mapService;
    }

    @PostMapping
    public ResponseEntity<MapResponse> createMap(@Valid @RequestBody MapRequest request) {
        MapResponse response = mapService.createMap(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<MapResponse>> getAllMaps() {
        return ResponseEntity.ok(mapService.getAllMaps());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MapResponse> getMapById(@PathVariable Long id) {
        return ResponseEntity.ok(mapService.getMapById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MapResponse> updateMap(
            @PathVariable Long id,
            @Valid @RequestBody MapRequest request) {
        return ResponseEntity.ok(mapService.updateMap(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMap(@PathVariable Long id) {
        mapService.deleteMap(id);
        return ResponseEntity.noContent().build();
    }
}
