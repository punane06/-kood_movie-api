package com.movies.controller;

import com.movies.model.Genre;
import com.movies.service.GenreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreService genreService;

    // Dependency Injection - Spring paneb ise teenuse siia sisse
    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    // 1. Hankige kõik žanrid (GET /api/genres)
    @GetMapping
    public List<Genre> getAll() {
        return genreService.getAllGenres();
    }

    // 2. Loo uus žanr (POST /api/genres)
    @PostMapping
    public ResponseEntity<Genre> createGenre(@Valid @RequestBody Genre genre) {
        Genre savedGenre = genreService.saveGenre(genre);
        return new ResponseEntity<>(savedGenre, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Genre getById(@PathVariable Long id) {
        return genreService.getGenreById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Genre create(@Valid @RequestBody Genre genre) {
        return genreService.createGenre(genre);
    }

    // PATCH meetod osaliseks uuendamiseks
    @PatchMapping("/{id}")
    public Genre update(@PathVariable Long id, @RequestBody Genre genre) {
        return genreService.updateGenre(id, genre);
    }

    // DELETE meetod force parameetriga
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
        genreService.deleteGenre(id, force);
    }
}