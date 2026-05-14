package com.example.gamefinder.service;

import com.example.gamefinder.model.Platform;
import com.example.gamefinder.repository.PlatformRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PlatformService {

    private final PlatformRepository platformRepository;

    public PlatformService(PlatformRepository platformRepository) {
        this.platformRepository = platformRepository;
     }

     public List<Platform> findAll() {
        return platformRepository.findAll();
     }


     public Platform getById(Long id) {
        return platformRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Game not found")
        );
     }

}
