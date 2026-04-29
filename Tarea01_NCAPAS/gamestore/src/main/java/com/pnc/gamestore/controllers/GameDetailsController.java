package com.pnc.gamestore.controllers;

import com.pnc.gamestore.domain.model.GameDetails;
import com.pnc.gamestore.services.GameDetailsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/gameDetails")
public class GameDetailsController {

    @Autowired
    private GameDetailsService gameDetailsService;

    @GetMapping("/{id}")
    public ResponseEntity<GameDetails> getById(@PathVariable UUID id){
        return ResponseEntity.ok(gameDetailsService.getById(id));
    }

    @PostMapping
    public ResponseEntity<GameDetails> createGameDetails(@Valid @RequestBody GameDetails gameDetails){
        return ResponseEntity.ok(gameDetailsService.createGameDetails(gameDetails));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GameDetails> updateGameDetails(@PathVariable UUID id, @RequestBody GameDetails gameDetails){
        gameDetails.setId(id);
        return ResponseEntity.ok(gameDetailsService.updateGameDetails(gameDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        gameDetailsService.deleteGameDetailsById(id);
        return ResponseEntity.noContent().build();
    }

}
