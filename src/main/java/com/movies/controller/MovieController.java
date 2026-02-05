
package com.movies.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movies.model.Movie;
import com.movies.service.MovieService;

/**
 * REST controller for managing Movie resources.
 */
@RestController
@RequestMapping("/api/movies")
public class MovieController {
    // GET /api/movies/search?title=matrix&page=0&size=10
    @GetMapping("/search")
    public org.springframework.data.domain.Page<Movie> searchMoviesByTitle(
            @org.springframework.web.bind.annotation.RequestParam("title") String title,
            @org.springframework.data.web.PageableDefault(size = 10) org.springframework.data.domain.Pageable pageable) {
        return movieService.searchMoviesByTitle(title, pageable);
    }
    @org.springframework.web.bind.annotation.PatchMapping("/{id}/actors")
    public org.springframework.http.ResponseEntity<Movie> updateMovieActors(
            @PathVariable Long id,
            @org.springframework.web.bind.annotation.RequestBody java.util.List<Long> actorIds) {
        Movie updated = movieService.updateMovieActors(id, actorIds);
        return new org.springframework.http.ResponseEntity<>(updated, org.springframework.http.HttpStatus.OK);
    }

    @org.springframework.web.bind.annotation.PostMapping
    public org.springframework.http.ResponseEntity<Movie> createMovie(@org.springframework.web.bind.annotation.RequestBody Movie movie) {
        // Eeldame, et Movie objektis on seotud žanrid ja näitlejad juba id-de või objektidena
        Movie saved = movieService.saveMovie(movie);
        return new org.springframework.http.ResponseEntity<>(saved, org.springframework.http.HttpStatus.CREATED);
    }
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // GET /api/movies?genre={genreId}&actor={actorId}&page={page}&size={size}
    @GetMapping
    public org.springframework.data.domain.Page<Movie> getAllMovies(
            @org.springframework.web.bind.annotation.RequestParam(value = "genre", required = false) Long genreId,
            @org.springframework.web.bind.annotation.RequestParam(value = "actor", required = false) Long actorId,
            @org.springframework.web.bind.annotation.RequestParam(value = "year", required = false) Integer year,
            @org.springframework.data.web.PageableDefault(size = 10) org.springframework.data.domain.Pageable pageable) {
        if (genreId != null) {
            return movieService.findMoviesByGenreId(genreId, pageable);
        }
        if (actorId != null) {
            return movieService.findMoviesByActorId(actorId, pageable);
        }
        if (year != null) {
            return movieService.findMoviesByReleaseYear(year, pageable);
        }
        return movieService.getAllMovies(pageable);
    }

    // GET /api/movies/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/movies/{id}/actors
    @GetMapping("/{id}/actors")
    public List<com.movies.model.Actor> getActorsForMovie(@PathVariable Long id) {
        return movieService.getMovieById(id)
                .map(Movie::getActors)
                .orElse(List.of());
    }
}
