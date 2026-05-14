package com.example.gamefinder.model;

import com.example.gamefinder.controller.GameController;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.hateoas.EntityModel;

import java.time.LocalDate;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Data
@Entity
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private LocalDate releaseDate;

    private Double rating;

    @ManyToOne
    private Genre genre;

    @ManyToOne
    private Platform platform;

    private String coverUrl;

    private String backdropUrl;

    private boolean inWishlist;

    public EntityModel<Game> toEntityModel() {
        var linkAllGame = linkTo(methodOn(GameController.class).findAll()).withRel("all-games").withTitle("All games");
        var linkSelf = linkTo(methodOn(GameController.class).findById(id)).withSelfRel().withTitle("Game details");
        var linkGenre = linkTo(methodOn(GameController.class).findByGenreId(genre.getId())).withRel("genre").withTitle("Genre details");
        var linkPlatform = linkTo(methodOn(GameController.class).findByPlatformId(platform.getId())).withRel("platform").withTitle("Platform details");
        return EntityModel.of(this, linkSelf, linkAllGame, linkGenre, linkPlatform);
    }
}
