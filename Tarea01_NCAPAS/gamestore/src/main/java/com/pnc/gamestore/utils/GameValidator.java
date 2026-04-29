package com.pnc.gamestore.utils;

import com.pnc.gamestore.domain.enums.Classification;
import com.pnc.gamestore.domain.model.Game;
import com.pnc.gamestore.domain.model.Platforms;
import com.pnc.gamestore.repositories.PlatformsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GameValidator {

    @Autowired
    private PlatformsRepository platformsRepository;

    public void validate(Game game) {
        if (game.getPlatforms() == null || game.getPlatforms().isEmpty()) {
            throw new IllegalArgumentException("El juego debe pertenecer a una plataforma");
        }

        List<Platforms> fullPlatforms = game.getPlatforms().stream()
                .map(p -> platformsRepository.findById(p.getId())
                        .orElseThrow(() -> new IllegalArgumentException("La plataforma no existe")))
                .toList();

        for (Platforms platform : fullPlatforms) {
            if (game.getClassification() == Classification.M &&
                    platform.getCompany().equalsIgnoreCase("Nintendo")) {
                throw new IllegalArgumentException("No se permiten juegos M para Nintendo");
            }
        }
    }
}
