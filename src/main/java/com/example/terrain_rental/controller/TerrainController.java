package com.example.terrain_rental.controller;

import com.example.terrain_rental.entity.Terrain;
import com.example.terrain_rental.repository.TerrainRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/terrains")
@RequiredArgsConstructor
public class TerrainController {

    private final TerrainRepository repository;

    @GetMapping
    public List<Terrain> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Terrain> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Terrain create(@RequestBody Terrain terrain) {
        return repository.save(terrain);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Terrain> update(
            @PathVariable Long id,
            @RequestBody Terrain updatedTerrain) {
        return repository.findById(id)
                .map(terrain -> {
                    terrain.setOwnerId(updatedTerrain.getOwnerId());
                    terrain.setTitle(updatedTerrain.getTitle());
                    terrain.setDescription(updatedTerrain.getDescription());
                    terrain.setLocation(updatedTerrain.getLocation());
                    terrain.setAreaSize(updatedTerrain.getAreaSize());
                    terrain.setPricePerDay(updatedTerrain.getPricePerDay());
                    terrain.setAvailableFrom(updatedTerrain.getAvailableFrom());
                    terrain.setAvailableTo(updatedTerrain.getAvailableTo());
                    terrain.setIsAvailable(updatedTerrain.getIsAvailable());
                    terrain.setMainImageId(updatedTerrain.getMainImageId());
                    return ResponseEntity.ok(repository.save(terrain));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}