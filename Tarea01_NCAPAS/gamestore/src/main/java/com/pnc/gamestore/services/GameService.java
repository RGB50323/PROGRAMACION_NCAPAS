package com.pnc.gamestore.services;

import com.pnc.gamestore.domain.enums.Classification;
import com.pnc.gamestore.domain.enums.Genre;
import com.pnc.gamestore.domain.model.Game;
import com.pnc.gamestore.domain.model.Platforms;
import com.pnc.gamestore.repositories.GameRepository;
import com.pnc.gamestore.repositories.PlatformsRepository;
import com.pnc.gamestore.utils.GameValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private GameValidator gameValidator;

    public List<Game> getAll() {
        return gameRepository.findAll();
    }

    public Game getById(Integer id){
        return gameRepository.findById(id).orElse(null);
    }

    public List<Game> findByGenre(Genre genre) {
        return gameRepository.findByGenreContaining(genre);
    }

    public Game createGame(Game game) {
        if (gameRepository.existsByName(game.getName())) {
            throw new IllegalArgumentException("Ya hay un juego con ese nombre");
        }
        gameValidator.validate(game);
        return gameRepository.save(game);
    }

    public void updateGame(Game game) {
        if (!gameRepository.existsById(game.getId())) {
            throw new IllegalArgumentException("El juego no existe");
        }
        gameValidator.validate(game);
        gameRepository.save(game);
    }

    public void deleteGame(Integer id){
        gameRepository.deleteById(id);
    }
}
