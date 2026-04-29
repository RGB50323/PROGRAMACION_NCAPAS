package com.pnc.gamestore.utils;

import com.pnc.gamestore.domain.model.GameDetails;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class GameDetailsValidator {

    public void validateGameDetails(GameDetails details) {
        int currentYear = LocalDate.now().getYear();
        if (details.getPublishYear() < 1975 || details.getPublishYear() > currentYear) {
            throw new IllegalArgumentException("El año de publicación debe estar entre 1975 y " + currentYear);
        }
    }

}
