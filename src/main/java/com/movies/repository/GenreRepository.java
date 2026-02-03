package com.movies.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.movies.model.Genre;

@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {
}