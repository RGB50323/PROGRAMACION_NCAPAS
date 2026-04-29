package com.pnc.gamestore.repositories;

import com.pnc.gamestore.domain.model.Game;
import com.pnc.gamestore.domain.model.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ReviewsRepository extends JpaRepository<Reviews, UUID> {

    @Modifying
    void deleteReviewsByUser(String user);

    boolean existsReviewsByUserAndGame(String user, Game game);

}
