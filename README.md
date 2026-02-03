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

Example: `GET /api/actors` returns all actors.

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
