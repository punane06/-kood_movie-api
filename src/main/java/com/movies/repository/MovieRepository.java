package com.movies.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.movies.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}