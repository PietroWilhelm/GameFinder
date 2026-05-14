package com.example.gamefinder.service;

import com.example.gamefinder.model.Genre;
import com.example.gamefinder.repository.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public List<Genre> getAll(){
        return genreRepository.findAll();
    }

    public Genre getById(Long id){
        return genreRepository.findById(id).orElseThrow();
    }



}
