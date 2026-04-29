package com.pnc.gamestore.repositories;

import com.pnc.gamestore.domain.model.Platforms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PlatformsRepository extends JpaRepository<Platforms, UUID> {}
