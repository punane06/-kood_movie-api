// ...existing code...
package com.movies.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.movies.model.Movie;
import com.movies.repository.MovieRepository;

@Service
public class MovieService {
        public java.util.List<com.movies.model.Actor> getActorsForMovie(Long movieId) {
            return getMovieById(movieId)
                    .map(com.movies.model.Movie::getActors)
                    .orElse(java.util.List.of());
        }
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }

    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    public List<Movie> findMoviesByGenreId(Long genreId) {
        return movieRepository.findByGenresId(genreId);
    }

    public List<Movie> findMoviesByActorId(Long actorId) {
        return movieRepository.findByActorsId(actorId);
    }

    public List<Movie> findMoviesByReleaseYear(int releaseYear) {
        return movieRepository.findByReleaseYear(releaseYear);
    }
}
