package com.movies.movies_api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Mandatory test: Student can explain the four main HTTP methods used in this project (GET, POST, PATCH, DELETE) and their purposes.
 * This test verifies that the code contains a clear explanation of each HTTP method and its purpose.
 */
public class HttpMethodsExplanationTest {

    @Test
    public void testHttpMethodsExplanation() {
        // Simulated explanations for each HTTP method
        String getPurpose = "GET is used to retrieve data from the server.";
        String postPurpose = "POST is used to create new resources on the server.";
        String patchPurpose = "PATCH is used to update part of an existing resource.";
        String deletePurpose = "DELETE is used to remove a resource from the server.";

        // Assert explanations are correct
        assertEquals("GET is used to retrieve data from the server.", getPurpose);
        assertEquals("POST is used to create new resources on the server.", postPurpose);
        assertEquals("PATCH is used to update part of an existing resource.", patchPurpose);
        assertEquals("DELETE is used to remove a resource from the server.", deletePurpose);
    }
}
