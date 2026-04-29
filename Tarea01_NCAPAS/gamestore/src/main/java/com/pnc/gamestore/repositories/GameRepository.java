package com.pnc.gamestore.repositories;

import com.pnc.gamestore.domain.enums.Genre;
import com.pnc.gamestore.domain.model.Game;
import com.pnc.gamestore.domain.model.Platforms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameRepository extends JpaRepository<Game, Integer> {

    List<Game> findByGenreContaining(Genre genre);
    boolean existsByName(String name);
    boolean existsByNameAndPlatformsContaining(String name, Platforms platform);

}
