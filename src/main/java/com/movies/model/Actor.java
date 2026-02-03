package com.movies.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


/**
 * Represents an actor in the movie database.
 */
@Entity
@Table(name = "actors")
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Actor name is mandatory")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Birth date is mandatory")
    @Column(nullable = false)
    private LocalDate birthDate;

    // Many-to-Many relationship with movies
    @ManyToMany(mappedBy = "actors")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<Movie> movies = new ArrayList<>();

    /**
     * Default constructor required by JPA.
     */
    public Actor() {}

    // Getters and Setters
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public List<Movie> getMovies() { return movies; }
    public void setMovies(List<Movie> movies) { this.movies = movies; }
}