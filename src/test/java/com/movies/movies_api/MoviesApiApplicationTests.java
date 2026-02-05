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

		// Query for 2020
		mockMvc.perform(get("/api/movies?year=2020"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].title").value("Movie 2020"))
				.andExpect(jsonPath("$[0].releaseYear").value(2020))
				.andExpect(jsonPath("$[0].duration").value(100));

		// Query for 2021
		mockMvc.perform(get("/api/movies?year=2021"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].title").value("Movie 2021"))
				.andExpect(jsonPath("$[0].releaseYear").value(2021))
				.andExpect(jsonPath("$[0].duration").value(110));
	}
}
