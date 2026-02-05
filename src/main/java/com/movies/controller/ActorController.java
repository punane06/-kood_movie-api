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

import com.movies.model.Actor;
import com.movies.service.ActorService;

import jakarta.validation.Valid;

/**
 * REST controller for managing Actor resources.
 */
@RestController
@RequestMapping("/api/actors")
public class ActorController {
    // GET /api/actors/{id}/movies
    @GetMapping("/{id}/movies")
    public List<com.movies.model.Movie> getMoviesForActor(@PathVariable Long id) {
        return actorService.getActorById(id).getMovies();
    }

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    // GET /api/actors (can also filter by name)
    @GetMapping
    public List<Actor> getActors(@RequestParam(required = false) String name) {
        if (name != null) {
            return actorService.findActorsByName(name);
        }
        return actorService.getAllActors();
    }

    // GET /api/actors/{id}
    @GetMapping("/{id}")
    public Actor getById(@PathVariable Long id) {
        return actorService.getActorById(id);
    }

    // POST /api/actors
    @PostMapping
    public ResponseEntity<Actor> createActor(@Valid @RequestBody Actor actor) {
        Actor savedActor = actorService.saveActor(actor);
        return new ResponseEntity<>(savedActor, HttpStatus.CREATED);
    }

    // PATCH /api/actors/{id}
    @PatchMapping("/{id}")
    public ResponseEntity<Actor> updateActor(@PathVariable Long id, @RequestBody Actor actor) {
        // Prevent id mutation via PATCH
        if (actor.getId() != null && !id.equals(actor.getId())) {
            throw new IllegalArgumentException("Actor id in request body must match path id and cannot be changed.");
        }
        Actor updated = actorService.updateActor(id, actor);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // DELETE /api/actors/{id}?force=true
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
        actorService.deleteActor(id, force);
    }
}