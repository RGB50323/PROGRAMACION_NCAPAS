package com.pnc.gamestore.services;

import com.pnc.gamestore.domain.model.Platforms;
import com.pnc.gamestore.repositories.PlatformsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PlatformsService {

    @Autowired
    private PlatformsRepository platformsRepository;

    public List<Platforms> getAllPlatforms(){
        return platformsRepository.findAll();
    }

    public Optional<Platforms> getPlatformById(UUID id) {
        return platformsRepository.findById(id);
    }

    public Platforms createPlatform(Platforms platforms){
        return platformsRepository.save(platforms);
    }

    public Platforms updatePlatform(Platforms platforms){
        return platformsRepository.save(platforms);
    }

    public void deletePlatformById(UUID id){
        platformsRepository.deleteById(id);
    }

}
