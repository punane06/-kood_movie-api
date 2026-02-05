package com.movies.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.movies.model.Genre;
import com.movies.service.GenreService;

import jakarta.validation.Valid;

/**
 * REST controller for managing Genre resources.
 */
@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreService genreService;

    // Dependency Injection - Spring automatically injects the service here
    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    // 1. Get all genres (GET /api/genres)
    @GetMapping
    public List<Genre> getAll() {
        return genreService.getAllGenres();
    }

    // 2. Create a new genre (POST /api/genres)
    @PostMapping
    public ResponseEntity<Genre> createGenre(@Valid @RequestBody Genre genre) {
        Genre savedGenre = genreService.saveGenre(genre);
        return new ResponseEntity<>(savedGenre, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Genre getById(@PathVariable Long id) {
        return genreService.getGenreById(id);
    }

    // Removed duplicate POST mapping to fix ambiguous mapping error

    // PATCH method for partial update
    @PatchMapping("/{id}")
    public ResponseEntity<Genre> update(@PathVariable Long id, @RequestBody Genre genre) {
        // Prevent id mutation via PATCH
        if (genre.getId() != null && !id.equals(genre.getId())) {
            throw new IllegalArgumentException("Genre id in request body must match path id and cannot be changed.");
        }
        Genre updated = genreService.updateGenre(id, genre);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // DELETE method with force parameter
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
        genreService.deleteGenre(id, force);
    }
}