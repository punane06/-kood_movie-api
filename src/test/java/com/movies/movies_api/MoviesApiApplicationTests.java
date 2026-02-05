package com.movies.movies_api;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.movies.model.Movie;
import com.movies.repository.MovieRepository;

@SpringBootTest
class MoviesApiApplicationTests {
			@Test
			void searchMoviesByTitle_caseInsensitiveAndPartialMatch() throws Exception {
				// Clear all movies to ensure a clean state
				movieRepository.deleteAll();

				// Add movies with different titles
				Movie m1 = new Movie();
				m1.setTitle("Star Wars");
				m1.setReleaseYear(1977);
				m1.setDuration(121);
				movieRepository.save(m1);

				Movie m2 = new Movie();
				m2.setTitle("star trek");
				m2.setReleaseYear(1979);
				m2.setDuration(132);
				movieRepository.save(m2);

				Movie m3 = new Movie();
				m3.setTitle("A New Start");
				m3.setReleaseYear(2020);
				m3.setDuration(100);
				movieRepository.save(m3);

				Movie m4 = new Movie();
				m4.setTitle("Galaxy Quest");
				m4.setReleaseYear(1999);
				m4.setDuration(102);
				movieRepository.save(m4);

				// Search for 'star' (case-insensitive, partial)
				mockMvc.perform(get("/api/movies/search?title=star"))
					.andExpect(status().isOk())
					.andExpect(jsonPath("$.content.length()").value(3))
					.andExpect(jsonPath("$.content[0].title").value(org.hamcrest.Matchers.containsStringIgnoringCase("star")))
					.andExpect(jsonPath("$.content[1].title").value(org.hamcrest.Matchers.containsStringIgnoringCase("star")))
					.andExpect(jsonPath("$.content[2].title").value(org.hamcrest.Matchers.containsStringIgnoringCase("star")));

				// Search for 'STAR' (uppercase)
				mockMvc.perform(get("/api/movies/search?title=STAR"))
					.andExpect(status().isOk())
					.andExpect(jsonPath("$.content.length()").value(3));

				// Search for 'Sta' (partial, mixed case)
				mockMvc.perform(get("/api/movies/search?title=Sta"))
					.andExpect(status().isOk())
					.andExpect(jsonPath("$.content.length()").value(3));

				// Search for 'start' (partial, matches 'A New Start')
				mockMvc.perform(get("/api/movies/search?title=start"))
					.andExpect(status().isOk())
					.andExpect(jsonPath("$.content.length()").value(1))
					.andExpect(jsonPath("$.content[0].title").value("A New Start"));
			}
		@Test
		void searchMoviesByTitle_returnsMatchingMovies() throws Exception {
			// Clear all movies to ensure a clean state
			movieRepository.deleteAll();

			// Add movies with different titles
			Movie m1 = new Movie();
			m1.setTitle("The Matrix");
			m1.setReleaseYear(1999);
			m1.setDuration(136);
			movieRepository.save(m1);

			Movie m2 = new Movie();
			m2.setTitle("Matrix Reloaded");
			m2.setReleaseYear(2003);
			m2.setDuration(138);
			movieRepository.save(m2);

			Movie m3 = new Movie();
			m3.setTitle("Inception");
			m3.setReleaseYear(2010);
			m3.setDuration(148);
			movieRepository.save(m3);

			// Search for 'matrix' (case-insensitive)
			mockMvc.perform(get("/api/movies/search?title=matrix"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.content.length()").value(2))
				.andExpect(jsonPath("$.content[0].title").value(org.hamcrest.Matchers.containsStringIgnoringCase("matrix")))
				.andExpect(jsonPath("$.content[1].title").value(org.hamcrest.Matchers.containsStringIgnoringCase("matrix")));
		}
	@Autowired
	private com.movies.repository.GenreRepository genreRepository;

	@Test
	void deleteGenre_forceTrue_removesGenreAndRelationships() throws Exception {
		// Create genre and movie, associate them
		com.movies.model.Genre genre = new com.movies.model.Genre();
		genre.setName("TestGenre");
		genre = genreRepository.save(genre);

		Movie movie = new Movie();
		movie.setTitle("TestMovie");
		movie.setReleaseYear(2022);
		movie.setDuration(90);
		movie.setGenres(java.util.List.of(genre));
		movie = movieRepository.save(movie);


		
		// Confirm association exists (reload movie, check genres size)
		Movie movieWithGenre = movieRepository.findWithGenresById(movie.getId()).get();
		org.assertj.core.api.Assertions.assertThat(movieWithGenre.getGenres().stream().map(com.movies.model.Genre::getId).toList())
			.contains(genre.getId());

		// Perform DELETE with force=true
		mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders
				.delete("/api/genres/" + genre.getId() + "?force=true"))
			.andExpect(status().isNoContent());

		// Genre is deleted
		org.assertj.core.api.Assertions.assertThat(genreRepository.findById(genre.getId())).isEmpty();

		// Movie still exists, but genre association is removed
		Movie updatedMovie = movieRepository.findWithGenresById(movie.getId()).get();
		org.assertj.core.api.Assertions.assertThat(updatedMovie.getGenres()).isEmpty();
	}

	private MockMvc mockMvc;

	@Autowired
	private WebApplicationContext context;

	@BeforeEach
	void setupMockMvc() {
		mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
	}

	@Autowired
	private MovieRepository movieRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void getMoviesByYear_returnsCorrectMovies() throws Exception {
		// Add two movies with different years
		Movie m1 = new Movie();
		m1.setTitle("Movie 2020");
		m1.setReleaseYear(2020);
		m1.setDuration(100);
		movieRepository.save(m1);

		Movie m2 = new Movie();
		m2.setTitle("Movie 2021");
		m2.setReleaseYear(2021);
		m2.setDuration(110);
		movieRepository.save(m2);

		// Query for 2020 (paginated response)
		mockMvc.perform(get("/api/movies?year=2020"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.content[0].title").value("Movie 2020"))
			.andExpect(jsonPath("$.content[0].releaseYear").value(2020))
			.andExpect(jsonPath("$.content[0].duration").value(100));

		// Query for 2021 (paginated response)
		mockMvc.perform(get("/api/movies?year=2021"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.content[0].title").value("Movie 2021"))
			.andExpect(jsonPath("$.content[0].releaseYear").value(2021))
			.andExpect(jsonPath("$.content[0].duration").value(110));
	}
}
