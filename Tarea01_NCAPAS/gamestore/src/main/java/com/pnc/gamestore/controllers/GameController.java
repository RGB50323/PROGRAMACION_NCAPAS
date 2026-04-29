package com.pnc.gamestore.controllers;

import com.pnc.gamestore.domain.enums.Genre;
import com.pnc.gamestore.domain.model.Game;
import com.pnc.gamestore.services.GameService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("game")
public class GameController {

    @Autowired
    private GameService gameService;

    @GetMapping
    public ResponseEntity<List<Game>> getAll(){
        return ResponseEntity.ok(gameService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Game> getById(@PathVariable Integer id){
        return ResponseEntity.ok(gameService.getById(id));
    }

    @GetMapping("/genre")
    public ResponseEntity<List<Game>> getByGenre(@Param("genre") Genre genre){
        return ResponseEntity.ok(gameService.findByGenre(genre));
    }

    @PostMapping
    public ResponseEntity<Game> createGame(@Valid @RequestBody Game game) {
        return ResponseEntity.ok(gameService.createGame(game));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateGame(@PathVariable Integer id, @RequestBody Game game){
        game.setId(id);
        gameService.updateGame(game);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGameById(@PathVariable Integer id){
        gameService.deleteGame(id);
        return ResponseEntity.noContent().build();
    }
}
