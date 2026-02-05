package com.movies.model;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;


/**
 * Represents a movie in the movie database.
 */
@Entity
public class Movie {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    private List<Genre> genres;

    @ManyToMany
    @jakarta.persistence.JoinTable(
        name = "movie_actor",
        joinColumns = @jakarta.persistence.JoinColumn(name = "movie_id"),
        inverseJoinColumns = @jakarta.persistence.JoinColumn(name = "actor_id")
    )
    private List<Actor> actors;

    @jakarta.validation.constraints.NotBlank(message = "Movie title is required")
    private String title;
    private int releaseYear;
    private int duration;

    // Getters and Setters
    public Long getId() { return id; }

    public List<Genre> getGenres() { return genres; }
    public void setGenres(List<Genre> genres) { this.genres = genres; }

    public List<Actor> getActors() { return actors; }
    public void setActors(List<Actor> actors) { this.actors = actors; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
}