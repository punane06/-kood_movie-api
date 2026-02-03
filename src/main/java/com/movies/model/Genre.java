package com.movies.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;


/**
 * Represents a genre in the movie database.
 */
@Entity
@Table(name = "genres")
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Genre name is required")
    @Column(nullable = false)
    private String name;

    // Relationship with movies. JsonIgnore prevents infinite recursion in responses.
    @ManyToMany(mappedBy = "genres")
    @JsonIgnore 
    private List<Movie> movies = new ArrayList<>();
    
    // Empty constructor is required for JPA
    /**
     * Default constructor required by JPA.
     */
    public Genre() {}

    // Getters and Setters (Right-click in VS Code -> Source Action -> Generate Getters and Setters) (NB! No setter for ID, as it is immutable)
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Movie> getMovies() { return movies; }
    public void setMovies(List<Movie> movies) { this.movies = movies; }
}