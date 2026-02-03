package com.movies.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.movies.model.Genre;
import com.movies.repository.GenreRepository;


/**
 * Service class for managing Genre entities.
 */
@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    /**
     * Retrieves all genres from the database.
     * @return list of all genres
     */
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    /**
     * Retrieves a genre by ID.
     * @param id genre ID
     * @return genre entity
     * @throws ResponseStatusException if not found
     */
    public Genre getGenreById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Genre not found"));
    }

    /**
     * Creates a new genre in the database.
     * @param genre genre entity
     * @return saved genre
     */
    public Genre createGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    /**
     * Updates an existing genre with new details.
     * @param id genre ID
     * @param genreDetails updated genre details
     * @return updated genre
     */
    public Genre updateGenre(Long id, Genre genreDetails) {
        Genre genre = getGenreById(id);
        if (genreDetails.getName() != null) {
            genre.setName(genreDetails.getName());
        }
        return genreRepository.save(genre);
    }

    /**
     * Saves a genre to the database.
     * @param genre genre entity
     * @return saved genre
     */
    public Genre saveGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    /**
     * Deletes a genre by ID. If force is false, prevents deletion if genre is associated with movies.
     * @param id genre ID
     * @param force whether to force deletion
     */
    public void deleteGenre(Long id, boolean force) {
        Genre genre = getGenreById(id);

    // Requirement: check related movies
        if (!genre.getMovies().isEmpty() && !force) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, 
                "Cannot delete genre '" + genre.getName() + "' because it has " + genre.getMovies().size() + " associated movies");
        }
        
        genreRepository.delete(genre);
    }
}