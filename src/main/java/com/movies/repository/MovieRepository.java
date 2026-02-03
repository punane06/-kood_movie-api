package com.movies.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movies.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
	// Finds all movies that have a genre with the given id
	java.util.List<Movie> findByGenresId(Long genreId);
}