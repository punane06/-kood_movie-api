
package com.movies.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.movies.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
	// Finds all movies with title containing (case-insensitive)
	Page<Movie> findByTitleContainingIgnoreCase(String title, Pageable pageable);
	// Finds all movies that have a genre with the given id
	Page<Movie> findByGenresId(Long genreId, Pageable pageable);

	// Finds all movies that have an actor with the given id
	Page<Movie> findByActorsId(Long actorId, Pageable pageable);

	// Finds all movies released in the given year
	Page<Movie> findByReleaseYear(int releaseYear, Pageable pageable);

	// Eagerly fetch genres for a movie by id (for testing lazy loading issues)
	@EntityGraph(attributePaths = "genres")
	Optional<Movie> findWithGenresById(Long id);
}