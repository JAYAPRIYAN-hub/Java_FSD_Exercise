# Java FSD Exercise

## Exercise 01: Spring Boot User Management

A REST API application for creating, viewing, searching, updating and deleting users.

### Requirements
- JDK 21 or later
- Internet connection for the first run (to download Maven if it is not installed and to resolve project dependencies)

### Run on Windows
1. Open the `01-Spring-Boot-User-Management` folder in a terminal.
2. Run:
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

### Run on macOS / Linux
1. Open the `01-Spring-Boot-User-Management` folder in a terminal.
2. Run:
   ```bash
   ./mvnw spring-boot:run
   ```

The included lightweight Maven Wrapper uses an installed Maven when available. Otherwise, it downloads Apache Maven 3.9.11 into your local Maven wrapper cache on first use.

### Run tests
- Windows: `.\mvnw.cmd test`
- macOS / Linux: `./mvnw test`

### API endpoints
- `POST /api/users` – create a user
- `GET /api/users` – list users
- `GET /api/users/{id}` – find a user
- `PUT /api/users/{id}` – update a user
- `DELETE /api/users/{id}` – delete a user

See `01-Spring-Boot-User-Management/User-Management-Guide.html` for details.
Database: H2 file-based database; MySQL is not required.
