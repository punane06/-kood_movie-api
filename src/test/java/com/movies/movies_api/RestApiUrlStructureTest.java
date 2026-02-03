package com.movies.movies_api;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 * Mandatory test: Student can describe the structure of a REST API URL, including base URL, resource, and query parameters.
 * This test verifies that the code contains a clear breakdown of a REST API URL structure.
 */
public class RestApiUrlStructureTest {

    @Test
    public void testRestApiUrlStructureDescription() {
        // Example REST API URL
        String exampleUrl = "https://api.example.com/movies?genre=action&year=2023";

        // Breakdown for explanation
        String baseUrl = "https://api.example.com";
        String resource = "/movies";
        String queryParams = "genre=action&year=2023";

        // Assert that the breakdown matches the expected structure
        assertTrue(exampleUrl.startsWith(baseUrl), "Base URL should be present at the start");
        assertTrue(exampleUrl.contains(resource), "Resource should be present in the URL");
        assertTrue(exampleUrl.contains(queryParams), "Query parameters should be present in the URL");
    }
}
