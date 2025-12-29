# Software Final

## English Version

### Description
Software final is a backend project built with Spring Boot.  
The project demonstrates layered architecture, database migrations, security, and REST API development.

### Technologies
- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- PostgreSQL
- Liquibase
- Gradle

### Functionality
- User registration and authentication
- Role-based access control
- User management
- Projects and tasks management
- Database migrations with initial data

### Roles
- ADMIN
- USER
- MANAGER

### Architecture
The application uses layered architecture:
- Controller — REST API endpoints
- Service — business logic
- Repository — database access
- Entity / DTO / Mapper — data model and transformation

### Database
- PostgreSQL is used as the database
- Tables and initial data are created automatically via Liquibase on application startup

### How to Run
1. Start PostgreSQL
2. Configure database connection in `application.yml`
3. Run the application:
   ```bash
   ./gradlew bootRun

### Tests
Unit tests are located in:
   ```bash
   ./gradlew test