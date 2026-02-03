package com.movies.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movies.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
	// Finds all movies that have a genre with the given id
	java.util.List<Movie> findByGenresId(Long genreId);

	// Finds all movies that have an actor with the given id
	java.util.List<Movie> findByActorsId(Long actorId);

	// Finds all movies released in the given year
	java.util.List<Movie> findByReleaseYear(int releaseYear);
}