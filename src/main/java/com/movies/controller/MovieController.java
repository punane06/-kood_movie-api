import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
    /**
     * PATCH /api/movies/{id} - update actors list
     */
    @PatchMapping("/{id}")
    public ResponseEntity<Movie> updateMovieActors(@PathVariable Long id, @RequestBody UpdateActorsRequest request) {
        Movie updated = movieService.updateMovieActors(id, request.actorIds);
        return ResponseEntity.ok(updated);
    }

    public static class UpdateActorsRequest {
        public java.util.List<Long> actorIds;
    }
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
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // GET /api/movies?genre={genreId}&actor={actorId}
    @GetMapping
    public List<Movie> getAllMovies(
            @org.springframework.web.bind.annotation.RequestParam(value = "genre", required = false) Long genreId,
            @org.springframework.web.bind.annotation.RequestParam(value = "actor", required = false) Long actorId,
            @org.springframework.web.bind.annotation.RequestParam(value = "year", required = false) Integer year) {
        if (genreId != null) {
            return movieService.findMoviesByGenreId(genreId);
        }
        if (actorId != null) {
            return movieService.findMoviesByActorId(actorId);
        }
        if (year != null) {
            return movieService.findMoviesByReleaseYear(year);
        }
        return movieService.getAllMovies();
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
