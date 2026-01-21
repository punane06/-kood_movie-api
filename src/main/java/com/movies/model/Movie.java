package com.movies.model;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Movie {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    private List<Genre> genres;
}