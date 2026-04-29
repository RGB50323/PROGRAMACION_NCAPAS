package com.pnc.gamestore.controllers;

import com.pnc.gamestore.domain.model.Platforms;
import com.pnc.gamestore.services.PlatformsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/platforms")
public class PlatformController {

    @Autowired
    private PlatformsService platformsService;

    @GetMapping
    public ResponseEntity<List<Platforms>> getAll(){
        return ResponseEntity.ok(platformsService.getAllPlatforms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Platforms> getById(@PathVariable UUID id){
        return ResponseEntity.ok(platformsService.getPlatformById(id).orElse(null));
    }

    @PostMapping
    public ResponseEntity<Platforms> createPlatform(@Valid @RequestBody Platforms platforms){
        return ResponseEntity.ok(platformsService.createPlatform(platforms));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Platforms> updatePlatform(@PathVariable UUID id, @RequestBody Platforms platforms){
        platforms.setId(id);
        return ResponseEntity.ok(platformsService.updatePlatform(platforms));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        platformsService.deletePlatformById(id);
        return ResponseEntity.noContent().build();
    }

}
