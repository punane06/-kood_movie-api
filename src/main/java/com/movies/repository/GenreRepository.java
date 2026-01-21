package com.movies.repository;

import com.movies.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {
    // Siia pole hetkel lisameetodeid vaja. 
    // JpaRepository annab meetodid nagu save(), findAll(), findById() jne.
}