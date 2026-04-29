package com.pnc.gamestore.repositories;

import com.pnc.gamestore.domain.model.GameDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GameDetailsRepository extends JpaRepository<GameDetails, UUID> { }