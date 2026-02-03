package com.movies.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.movies.exception.ResourceNotFoundException;
import com.movies.model.Actor;
import com.movies.repository.ActorRepository;

@Service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    public List<Actor> findActorsByName(String name) {
        return actorRepository.findByNameContainingIgnoreCase(name);
    }

    public Actor getActorById(Long id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id: " + id));
    }

    public Actor saveActor(Actor actor) {
        return actorRepository.save(actor);
    }

    @Transactional
    public Actor updateActor(Long id, Actor actorDetails) {
        Actor actor = getActorById(id);

        // Partial update logic for PATCH
        if (actorDetails.getName() != null) {
            actor.setName(actorDetails.getName());
        }
        if (actorDetails.getBirthDate() != null) {
            actor.setBirthDate(actorDetails.getBirthDate());
        }
        // Movies association updates can be added here once Movie entity is fully ready

        return actorRepository.save(actor);
    }

    @Transactional
    public void deleteActor(Long id, boolean force) {
        Actor actor = getActorById(id);

        int movieCount = actor.getMovies().size();

        if (!force && movieCount > 0) {
            throw new IllegalStateException("Unable to delete actor '" + actor.getName() + 
                "' as they are associated with " + movieCount + " movies");
        }

        // If force is true, JPA @ManyToMany handles relationship removal if configured correctly
        actorRepository.delete(actor);
    }
}