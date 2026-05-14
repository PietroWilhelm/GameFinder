package com.example.gamefinder.controller;


import com.example.gamefinder.model.Game;
import com.example.gamefinder.service.GameService;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<EntityModel<Game>> findAll() {
        return gameService.findAll().stream().map(Game::toEntityModel).toList();
    }


    @GetMapping("/{id}")
    public EntityModel<Game> findById(@PathVariable Long id) {
       return gameService.findById(id).toEntityModel();
    }

    @GetMapping("/genre/{genreId}")
    public List<EntityModel<Game>> findByGenreId(@PathVariable Long genreId) {
        return gameService.findGameByGenreId(genreId).stream().map(Game::toEntityModel).toList();
    }

    @GetMapping("/platform/{platformId}")
    public List<EntityModel<Game>> findByPlatformId(@PathVariable Long platformId) {
        return gameService.findGameByPlatformId(platformId).stream().map(Game::toEntityModel).toList();
    }
}
