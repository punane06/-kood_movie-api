package com.movies.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "genres")
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Žanri nimi on kohustuslik")
    @Column(nullable = false)
    private String name;

    // Seos filmidega. JsonIgnore takistab lõpmatut kordust (infinite recursion) vastuses.
    @ManyToMany(mappedBy = "genres")
    @JsonIgnore 
    private List<Movie> movies = new ArrayList<>();
    
    // Tühi konstruktor on JPA jaoks vajalik
    public Genre() {}

    // Getterid ja Setterid (VS Code-is saad paremklõps -> Source Action -> Generate Getters and Setters) ja (NB! ID-le setterit ei tee, sest see on muudetamatu)
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Movie> getMovies() { return movies; }
    public void setMovies(List<Movie> movies) { this.movies = movies; }
}