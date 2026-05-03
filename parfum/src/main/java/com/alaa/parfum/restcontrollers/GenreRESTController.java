package com.alaa.parfum.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.alaa.entities.Genre;
import com.alaa.repos.GenreRepository;

/**
 * Web Services REST pour la gestion des Genres de Parfum.
 *
 * Base URL : /api/genre
 *
 *   GET  /api/genre        → tous les genres
 *   GET  /api/genre/{id}   → un genre par id
 */
@RestController
@RequestMapping("/api/genre")
@CrossOrigin("*")
public class GenreRESTController {

    @Autowired
    GenreRepository genreRepository;

    @RequestMapping(method = RequestMethod.GET)
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Genre getGenreById(@PathVariable("id") Long id) {
        return genreRepository.findById(id).get();
    }

    @RequestMapping(method = RequestMethod.POST)
    public Genre createGenre(@org.springframework.web.bind.annotation.RequestBody Genre genre) {
        return genreRepository.save(genre);
    }
}
