# Movie API

A simple Spring Boot REST API for managing movies, actors, and genres. Designed for learning and practical exercises.

## Features

- Manage movies, actors, and genres
- CRUD operations via REST endpoints
- SQLite database (easy setup, no extra installation)
- Sample data loaded on startup
- Clean code, English-only comments and documentation
- Exception handling for missing resources
- Ready for testing and extension

## Getting Started

### Prerequisites

- Java 17 or newer
- Maven

### Running the Application

1. Clone the repository or download the project files.
2. Open the project in your IDE (e.g., VS Code, IntelliJ).
3. Build and run:
   - In terminal: `./mvnw spring-boot:run` (Linux/Mac) or `mvnw.cmd spring-boot:run` (Windows)
   - Or run `MoviesApiApplication` class from your IDE
4. The API will start at `http://localhost:8080`


### API Endpoints

- **Actors**: `/api/actors`
- **Genres**: `/api/genres`
- **Movies**: `/api/movies`

Each resource supports standard HTTP methods:

- `GET` (list, get by id)
- `POST` (create)
- `PATCH` (update)
- `DELETE` (remove)

#### Example Requests

- Get all actors:
   - `GET /api/actors`
   - Response: `[ { "id": 1, "name": "Keanu Reeves", ... }, ... ]`
- Create a new movie:
   - `POST /api/movies`
   - Request body:
      ```json
      {
         "title": "The Matrix",
         "releaseYear": 1999,
         "duration": 136,
         "genres": [ { "id": 1 } ],
         "actors": [ { "id": 1 }, { "id": 2 } ]
      }
      ```
   - Response: `201 Created` and the created movie object
- Update an actor:
   - `PATCH /api/actors/1`
   - Request body: `{ "name": "New Name" }`
- Delete a genre:
   - `DELETE /api/genres/1`

#### Error Handling

- If you request a non-existent resource, you get `404 Not Found` and a clear error message.
- Invalid input (e.g., missing required fields) returns `400 Bad Request` with details.
- Trying to delete a genre or actor with existing relationships (without `force=true`) returns `400 Bad Request` and a descriptive message.

#### API Testing with Postman

- A ready-made Postman collection is included: `Movie Database API.postman_collection.json`
- Import it into Postman to test all endpoints quickly.

#### Extending the Project

- To add new fields to an entity, update the model class and (optionally) validation annotations.
- To add new endpoints, create methods in the appropriate controller and service.
- All code is organized by feature for easy navigation and extension.


### Database

- Uses SQLite (`movies.db` file created automatically)
- Sample data (genres, actors, movies) loaded on startup


### Testing

- Run tests with: `./mvnw test` or `mvnw.cmd test`
- Tests check main functionality and error handling

## Project Structure

- `src/main/java/com/movies/model` — Entities
- `src/main/java/com/movies/repository` — Data access
- `src/main/java/com/movies/service` — Business logic
- `src/main/java/com/movies/controller` — REST endpoints
- `src/main/java/com/movies/exception` — Error handling
- `src/main/resources/application.properties` — Configuration

## Authors

- Kadi Kerner
- Raili Hurt
