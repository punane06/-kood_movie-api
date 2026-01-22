package com.movies.controller;

import com.movies.model.Actor;
import com.movies.service.ActorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/actors")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    // GET /api/actors (saab ka nime järgi filtreerida)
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
    public Actor updateActor(@PathVariable Long id, @RequestBody Actor actor) {
        return actorService.updateActor(id, actor);
    }

    // DELETE /api/actors/{id}?force=true
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
        actorService.deleteActor(id, force);
    }
}