package com.movies.service;

import com.movies.model.Genre;
import com.movies.repository.GenreRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    public Genre getGenreById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Genre not found"));
    }

    public Genre createGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    public Genre updateGenre(Long id, Genre genreDetails) {
        Genre genre = getGenreById(id);
        if (genreDetails.getName() != null) {
            genre.setName(genreDetails.getName());
        }
        return genreRepository.save(genre);
    }

    public Genre saveGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    public void deleteGenre(Long id, boolean force) {
        Genre genre = getGenreById(id);

    // Ülesande nõue: kontrolli seotud filme
        if (!genre.getMovies().isEmpty() && !force) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, 
                "Cannot delete genre '" + genre.getName() + "' because it has " + genre.getMovies().size() + " associated movies");
        }
        
        genreRepository.delete(genre);
    }
}