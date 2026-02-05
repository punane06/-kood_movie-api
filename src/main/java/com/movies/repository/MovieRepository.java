
package com.movies.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.movies.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
	// Finds all movies that have a genre with the given id
	List<Movie> findByGenresId(Long genreId);

	// Finds all movies that have an actor with the given id
	List<Movie> findByActorsId(Long actorId);

	// Finds all movies released in the given year
	List<Movie> findByReleaseYear(int releaseYear);

	// Eagerly fetch genres for a movie by id (for testing lazy loading issues)
	@EntityGraph(attributePaths = "genres")
	Optional<Movie> findWithGenresById(Long id);
}