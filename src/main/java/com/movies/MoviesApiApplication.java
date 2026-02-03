package com.movies;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/**
 * Main entry point for the Movie API Spring Boot application.
 */
@SpringBootApplication
public class MoviesApiApplication {

	/**
	 * Starts the Spring Boot application.
	 * @param args command line arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(MoviesApiApplication.class, args);
	}

}
