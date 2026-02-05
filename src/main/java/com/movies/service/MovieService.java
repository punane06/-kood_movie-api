
package com.movies.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.movies.model.Actor;
import com.movies.model.Movie;
import com.movies.repository.ActorRepository;
import com.movies.repository.MovieRepository;

@Service
public class MovieService {
        public org.springframework.data.domain.Page<Movie> searchMoviesByTitle(String title, org.springframework.data.domain.Pageable pageable) {
            return movieRepository.findByTitleContainingIgnoreCase(title, pageable);
        }
    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;

    public MovieService(MovieRepository movieRepository, ActorRepository actorRepository) {
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
    }

    /**
     * Updates the actors list for a movie.
     * @param movieId movie ID
     * @param actorIds list of actor IDs
     * @return updated movie
     */
    public Movie updateMovieActors(Long movieId, List<Long> actorIds) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        List<Actor> actors = actorRepository.findAllById(actorIds);
        movie.setActors(actors);
        return movieRepository.save(movie);
    }

    public org.springframework.data.domain.Page<Movie> getAllMovies(org.springframework.data.domain.Pageable pageable) {
        return movieRepository.findAll(pageable);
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

    public org.springframework.data.domain.Page<Movie> findMoviesByGenreId(Long genreId, org.springframework.data.domain.Pageable pageable) {
        return movieRepository.findByGenresId(genreId, pageable);
    }

    public org.springframework.data.domain.Page<Movie> findMoviesByActorId(Long actorId, org.springframework.data.domain.Pageable pageable) {
        return movieRepository.findByActorsId(actorId, pageable);
    }

    public org.springframework.data.domain.Page<Movie> findMoviesByReleaseYear(int releaseYear, org.springframework.data.domain.Pageable pageable) {
        return movieRepository.findByReleaseYear(releaseYear, pageable);
    }

    public java.util.List<com.movies.model.Actor> getActorsForMovie(Long movieId) {
        return getMovieById(movieId)
                .map(com.movies.model.Movie::getActors)
                .orElse(java.util.List.of());
    }
}

// ...existing code...
