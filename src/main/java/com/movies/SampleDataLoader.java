package com.movies;

import java.time.LocalDate;
import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.movies.model.Actor;
import com.movies.model.Genre;
import com.movies.model.Movie;
import com.movies.repository.ActorRepository;
import com.movies.repository.GenreRepository;
import com.movies.repository.MovieRepository;

/**
 * Loads sample data into the database at application startup (for development/testing).
 */
@Component
public class SampleDataLoader implements CommandLineRunner {

    private final ActorRepository actorRepo;
    private final GenreRepository genreRepo;
    private final MovieRepository movieRepo;

    public SampleDataLoader(ActorRepository actorRepo, GenreRepository genreRepo, MovieRepository movieRepo) {
        this.actorRepo = actorRepo;
        this.genreRepo = genreRepo;
        this.movieRepo = movieRepo;
    }

    @Override
    /**
     * Populates the database with sample genres, actors, and movies.
     * @param args command line arguments
     */
    public void run(String... args) {
        // Sample genres
        Genre action = new Genre(); action.setName("Action");
        Genre drama = new Genre(); drama.setName("Drama");
        Genre comedy = new Genre(); comedy.setName("Comedy");
        Genre sciFi = new Genre(); sciFi.setName("Sci-Fi");
        Genre thriller = new Genre(); thriller.setName("Thriller");
        genreRepo.saveAll(Arrays.asList(action, drama, comedy, sciFi, thriller));

        // Sample actors
        Actor tomHanks = new Actor(); tomHanks.setName("Tom Hanks"); tomHanks.setBirthDate(LocalDate.of(1956, 7, 9));
        Actor merylStreep = new Actor(); merylStreep.setName("Meryl Streep"); merylStreep.setBirthDate(LocalDate.of(1949, 6, 22));
        actorRepo.saveAll(Arrays.asList(tomHanks, merylStreep));

        // Sample movies
        Movie inception = new Movie(); inception.setTitle("Inception"); inception.setReleaseYear(2010); inception.setDuration(148);
        inception.setGenres(Arrays.asList(action, sciFi, thriller));
        inception.setActors(Arrays.asList(tomHanks));
        movieRepo.save(inception);

        tomHanks.setMovies(Arrays.asList(inception));
        actorRepo.save(tomHanks);
    }
}
