package com.pnc.gamestore.services;

import com.pnc.gamestore.domain.model.GameDetails;
import com.pnc.gamestore.repositories.GameDetailsRepository;
import com.pnc.gamestore.utils.GameDetailsValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class GameDetailsService {

    @Autowired
    private GameDetailsRepository gameDetailsRepository;

    @Autowired
    private GameDetailsValidator gameDetailsValidator;

    public GameDetails getById(UUID id){
        return gameDetailsRepository.findById(id).orElse(null);
    }

    public GameDetails createGameDetails(GameDetails gameDetails){

        gameDetailsValidator.validateGameDetails(gameDetails);
        return gameDetailsRepository.save(gameDetails);
    }

    public GameDetails updateGameDetails(GameDetails gameDetails){
        gameDetailsValidator.validateGameDetails(gameDetails);
        return gameDetailsRepository.save(gameDetails);
    }

    public void deleteGameDetailsById(UUID id){
        gameDetailsRepository.deleteById(id);
    }
}