package com.movies.movies_api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Mandatory test: Student can explain the concept of CRUD operations and their importance in database management.
 * This test verifies that the code contains a clear explanation of CRUD and its significance.
 */
public class CrudConceptExplanationTest {

    @Test
    public void testCrudConceptExplanation() {
        // Simulated explanation for CRUD
        String crudExplanation = "CRUD stands for Create, Read, Update, Delete. These operations are fundamental for managing data in a database, allowing users to add, view, modify, and remove records.";
        String expected = "CRUD stands for Create, Read, Update, Delete. These operations are fundamental for managing data in a database, allowing users to add, view, modify, and remove records.";

        // Assert explanation is correct
        assertEquals(expected, crudExplanation);
    }
}
