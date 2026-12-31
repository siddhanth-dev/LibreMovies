# LibreMovies

![Java](https://img.shields.io/badge/Java-17-ED8B00)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.8-6DB33F)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36)
![License](https://img.shields.io/badge/License-MIT-blue)

A full-stack movie library management application built with Java and Spring Boot. LibreMovies allows users to create, organize and manage personal movie collections through a secure, account-based platform with role-based administrative functionality.

## Features

### User Features

- User registration and authentication.
- Personalized movie collections with user-level data isolation.
- Add, edit and delete movies.
- Case-insensitive movie search by title.
- Paginated movie listings.
- Responsive, dark-themed user interface.

### Administrative Features

- View registered users and their assigned roles.
- Access individual user libraries for content moderation.
- Remove movies from user collections.
- Delete regular user accounts and their associated data.
- Protected administrator accounts.

### Security

- BCrypt password hashing.
- Role-based access control using Spring Security.
- Cross-Site Request Forgery (CSRF) protection.
- Server-side resource ownership verification.
- Protection against unauthorized resource access.
- Registration privilege escalation prevention.
- Environment-based credential management.
- Protected state-changing operations using POST requests.

## Technology Stack

| Component | Technology |
|---|---|
| Language | Java 17 |
| Backend Framework | Spring Boot 3.5.8 |
| Security | Spring Security |
| Persistence | Spring Data JPA, Hibernate |
| Frontend | Thymeleaf, HTML5, CSS3 |
| Database | MySQL |
| Build Tool | Apache Maven |
| Version Control | Git, GitHub |

## Application Architecture

LibreMovies follows a layered MVC architecture, separating presentation, business logic, data access and security responsibilities.

```text
Client Browser
      |
      v
Spring Security
      |
      v
Controllers
      |
      v
Service Layer
      |
      v
Repository Layer
      |
      v
MySQL Database
```

- **Controller Layer:** Handles HTTP requests, application routing and view rendering.
- **Service Layer:** Implements movie management logic, resource ownership verification and transaction management.
- **Repository Layer:** Handles database operations through Spring Data JPA.
- **Entity Layer:** Defines persistent data models and relationships.
- **Configuration Layer:** Manages authentication, authorization and application initialization.
- **Presentation Layer:** Provides server-rendered user interfaces using Thymeleaf.

## Screenshots

### Movie Dashboard

<img width="100%" alt="LibreMovies movie dashboard" src="https://github.com/user-attachments/assets/fc29a3b3-d578-4544-96f5-dedbe099f440" />

### Administrator Dashboard

<img width="100%" alt="LibreMovies administrator dashboard" src="https://github.com/user-attachments/assets/7e8172ac-ced2-458c-96f8-ba9f4ab086e0" />

### User Registration

<img width="100%" alt="LibreMovies registration page" src="https://github.com/user-attachments/assets/9e078fe9-665f-4c35-aedd-04ffdc8c4fae" />

## Getting Started

### Prerequisites

Ensure the following software is installed:

- Java Development Kit (JDK) 17 or later, compatible with Spring Boot 3.5.
- Apache Maven 3.6.3 or later.
- MySQL Server 8.0 or later.
- Git.

### 1. Clone the Repository

```bash
git clone https://github.com/siddhanth-dev/LibreMovies.git
cd LibreMovies
```

### 2. Configure the Database

Connect to MySQL using an administrator account and execute the following SQL statements:

```sql
CREATE DATABASE moviedb;

CREATE USER 'appuser'@'localhost'
IDENTIFIED BY 'your_secure_password';

GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX, REFERENCES
ON moviedb.* TO 'appuser'@'localhost';
```

Replace the example password with a strong password.

The application uses Hibernate to initialize and update the required database tables.

### 3. Configure Environment Variables

Database credentials are supplied through environment variables rather than hardcoded application configuration.

For Linux and macOS:

```bash
export DB_URL="jdbc:mysql://localhost:3306/moviedb"
export DB_USERNAME="appuser"
export DB_PASSWORD="your_database_password"
```

For Windows PowerShell:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/moviedb"
$env:DB_USERNAME="appuser"
$env:DB_PASSWORD="your_database_password"
```

### Environment Variable Reference

| Variable | Required | Default |
|---|---|---|
| `DB_URL` | No | `jdbc:mysql://localhost:3306/moviedb` |
| `DB_USERNAME` | Yes | None |
| `DB_PASSWORD` | Yes | None |
| `DDL_AUTO` | No | `update` |
| `SHOW_SQL` | No | `false` |
| `ADMIN_USERNAME` | No | None |
| `ADMIN_PASSWORD` | No | None |

### 4. Configure the Administrator Account

Administrator creation is optional and controlled through environment variables.

For Linux and macOS:

```bash
export ADMIN_USERNAME="admin"
export ADMIN_PASSWORD="your_secure_admin_password"
```

For Windows PowerShell:

```powershell
$env:ADMIN_USERNAME="admin"
$env:ADMIN_PASSWORD="your_secure_admin_password"
```

During startup, the application creates an administrator account if both variables are provided and the specified username does not already exist.

Existing accounts are not overwritten.

No default administrator password is included in the source code.

### 5. Build and Run

Run the application using Maven:

```bash
mvn spring-boot:run
```

Alternatively, build an executable JAR:

```bash
mvn clean package
```

After a successful build, run:

```bash
java -jar target/LibreMovies-0.0.1-SNAPSHOT.jar
```

### 6. Access the Application

Open the following address in your browser:

```text
http://localhost:8080
```

Register a new account or sign in using your configured administrator credentials.

## Project Structure

```text
LibreMovies/
├── src/
│   ├── main/
│   │   ├── java/com/mvlb/libremovie/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── LibreMovieApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   └── css/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
│       └── java/
├── .gitignore
├── pom.xml
└── README.md
```

## Database Design

The application uses two primary entities:

### User

| Field | Description |
|---|---|
| `id` | Unique user identifier |
| `username` | Unique login username |
| `fullName` | User's full name |
| `email` | Unique email address |
| `password` | BCrypt-hashed password |
| `role` | Assigned authorization role |

### Movie

| Field | Description |
|---|---|
| `id` | Unique movie identifier |
| `title` | Movie title |
| `genre` | Movie genre |
| `director` | Movie director |
| `year` | Release year |
| `user_id` | Reference to the movie owner |

### Entity Relationship

```text
┌─────────────────┐        ┌─────────────────┐
│      User       │        │      Movie      │
├─────────────────┤        ├─────────────────┤
│ id (PK)         │        │ id (PK)         │
│ username        │        │ title           │
│ fullName        │ 1    N │ genre           │
│ email           ├────────┤ director        │
│ password        │        │ year            │
│ role            │        │ user_id (FK)    │
└─────────────────┘        └─────────────────┘
```

A user can own multiple movies, while each movie belongs to a single user. Deleting a user through the administrative interface also removes their associated movies through JPA cascade operations.

## Authorization Model

| Operation | Guest | User | Administrator |
|---|---|---|---|
| Register an account | Yes | Yes | Yes |
| Log in | Yes | Yes | Yes |
| Manage personal movies | No | Yes | Yes |
| Access another user's library | No | No | Yes |
| View registered users | No | No | Yes |
| Delete another user's movies | No | No | Yes |
| Delete regular users | No | No | Yes |
| Delete administrator accounts through dashboard | No | No | No |

Administrative operations are restricted to authorized administrator accounts.

## Testing

Run the existing Maven test suite:

```bash
mvn test
```

The database service and required environment variables must be configured before running application-context tests.

Manual functional and security testing covers:

- User registration and authentication.
- Movie creation, retrieval, editing and deletion.
- Movie search and pagination.
- Administrative access restrictions.
- Unauthorized movie access prevention.
- Rejection of GET-based movie deletion.
- User session logout.

Comprehensive automated regression testing is planned.

## Known Limitations

- Database migrations are currently managed through Hibernate schema updates.
- Automated test coverage is limited.
- Advanced movie metadata integration is not yet implemented.
- Search results are not independently paginated.
- Administrative library views currently retrieve a limited number of records.
- Registration and movie input validation require further refinement.

## Development Roadmap

- [x] User authentication and registration
- [x] Personal movie library management
- [x] Search and pagination
- [x] Administrative dashboard
- [x] Role-based access control
- [x] Resource ownership verification
- [x] CSRF protection
- [x] Environment-based credential management
- [ ] Dedicated Data Transfer Objects (DTOs)
- [ ] Comprehensive server-side validation
- [ ] Automated unit and integration tests
- [ ] Security regression tests
- [ ] Database migrations using Flyway
- [ ] Docker and Docker Compose configuration
- [ ] GitHub Actions CI pipeline
- [ ] External movie metadata integration
- [ ] Advanced filtering and sorting
- [ ] Watchlists, ratings and reviews
- [ ] Production deployment

## Contributing

Bug reports, improvement suggestions and pull requests are welcome.

When contributing:

1. Fork the repository.
2. Create a feature branch.
3. Make and test your changes.
4. Commit with a descriptive message.
5. Submit a pull request.

## Author

**Siddhanth Nair**

Computer Science and Engineering Student

- GitHub: [siddhanth-dev](https://github.com/siddhanth-dev)