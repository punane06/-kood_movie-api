package com.movies.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.movies.exception.ResourceNotFoundException;
import com.movies.model.Actor;
import com.movies.repository.ActorRepository;


/**
 * Service class for managing Actor entities.
 */
@Service
public class ActorService {
    /**
     * Retrieves all movies for a given actor ID.
     * @param actorId actor ID
     * @return list of movies the actor has appeared in
     */
    public java.util.List<com.movies.model.Movie> getMoviesForActor(Long actorId) {
        return getActorById(actorId).getMovies();
    }

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    /**
     * Retrieves all actors from the database.
     * @return list of all actors
     */
    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    /**
     * Finds actors by name (case-insensitive, partial match).
     * @param name part of the actor's name
     * @return list of matching actors
     */
    public List<Actor> findActorsByName(String name) {
        return actorRepository.findByNameContainingIgnoreCase(name);
    }

    /**
     * Retrieves an actor by ID.
     * @param id actor ID
     * @return actor entity
     * @throws ResourceNotFoundException if not found
     */
    public Actor getActorById(Long id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id: " + id));
    }

    /**
     * Saves a new actor to the database.
     * @param actor actor entity
     * @return saved actor
     */
    public Actor saveActor(Actor actor) {
        return actorRepository.save(actor);
    }

    @Transactional
    /**
     * Updates an existing actor with new details.
     * @param id actor ID
     * @param actorDetails updated actor details
     * @return updated actor
     */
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
    /**
     * Deletes an actor by ID. If force is false, prevents deletion if actor is associated with movies.
     * @param id actor ID
     * @param force whether to force deletion
     */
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