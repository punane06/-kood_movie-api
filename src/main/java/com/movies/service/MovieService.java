package com.movies.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.movies.model.Movie;
import com.movies.repository.MovieRepository;

/**
 * Service class for managing Movie entities.
 */
@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    /**
     * Retrieves all movies from the database.
     * @return list of all movies
     */
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    /**
     * Retrieves a movie by ID.
     * @param id movie ID
     * @return movie entity, or empty if not found
     */
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }

    /**
     * Saves a new or updated movie to the database.
     * @param movie movie entity
     * @return saved movie
     */
    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    /**
     * Deletes a movie by ID.
     * @param id movie ID
     */
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    /**
     * Finds movies by genre id.
     * @param genreId genre ID
     * @return list of movies with the given genre
     */
    public List<Movie> findMoviesByGenreId(Long genreId) {
        return movieRepository.findByGenresId(genreId);
    }

    /**
     * Finds movies by actor id.
     * @param actorId actor ID
     * @return list of movies with the given actor
     */
    public List<Movie> findMoviesByActorId(Long actorId) {
        return movieRepository.findByActorsId(actorId);
    }
}
