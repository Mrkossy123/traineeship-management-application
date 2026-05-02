# Traineeship Management Application

A Spring Boot web application for managing university traineeship positions.

The system allows students, companies, professors and the traineeship committee to participate in the full traineeship lifecycle: registration, profile creation, position announcement, student application, position assignment, supervisor assignment, logbook submission, evaluation and final completion.

---

## Team

| Role | Name |
|---|---|
| Product Owner | Gerasimos Pitoulis |
| Scrum Master | Panagiotis Paris Chatzopoulos |
| Development Team | Gerasimos Pitoulis, Panagiotis Paris Chatzopoulos, Kostas Kossyvakis |

---

## Technologies Used

- Java 17
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Thymeleaf
- Maven
- MySQL
- JUnit
- Mockito
- Eclipse IDE

---

## Main Functionality

The application supports four main user roles:

### Student

Students can:

- Register and log in
- Create and update their profile
- Add:
  - full name
  - university ID number
  - interests
  - skills
  - preferred traineeship location
- Apply for a traineeship
- Fill in their traineeship logbook after assignment

### Company

Companies can:

- Register and log in
- Create and update their company profile
- Add:
  - company name
  - company location
- Announce available traineeship positions
- View available positions they have created
- View positions assigned to students
- Delete available positions
- Evaluate assigned traineeships

### Professor

Professors can:

- Register and log in
- Create and update their profile
- Add:
  - full name
  - interests
- View traineeship positions they supervise
- Evaluate assigned traineeships
- Evaluate both:
  - the student
  - the hosting company

### Traineeship Committee

The traineeship committee can:

- View students who applied for traineeships
- Search suitable traineeship positions for students
- Assign traineeship positions to students
- Assign supervising professors to traineeships
- View traineeships in progress
- Monitor evaluations
- Complete a traineeship process with a pass or fail result

---

## User Stories / Use Cases

| ID | Use Case | Actor |
|---|---|---|
| UC1 | Create Account | User |
| UC2 | Login | User |
| UC3 | Logout | User |
| UC4 | Create Student Profile | Student |
| UC5 | Fill Traineeship Logbook | Student |
| UC6 | Create Company Profile | Company |
| UC7 | View Available Positions | Company |
| UC8 | View Assigned Positions | Company |
| UC9 | Create Traineeship Position | Company |
| UC10 | Delete Traineeship Position | Company |
| UC11 | Evaluate Traineeship as Company | Company |
| UC12 | Create Professor Profile | Professor |
| UC13 | View Supervised Positions | Professor |
| UC14 | Evaluate Traineeship as Professor | Professor |
| UC15 | View Students List | Committee |
| UC16 | Search Suitable Traineeship Positions | Committee |
| UC17 | Assign Traineeship to Student | Committee |
| UC18 | Assign Supervisor to Traineeship | Committee |
| UC19 | View Traineeships in Progress | Committee |
| UC20 | View Traineeships for Evaluation | Committee |

---

## Scrum Sprints

| Sprint | Begin Date | End Date | Duration | User Stories |
|---|---|---|---|---|
| Sprint 1 | 25/03/2025 | 31/03/2025 | 1 week | US1 - US4 |
| Sprint 2 | 01/04/2025 | 07/04/2025 | 1 week | US5, US7, US13 |
| Sprint 3 | 08/04/2025 | 14/04/2025 | 1 week | US9 - US11 |
| Sprint 4 | 22/04/2025 | 28/04/2025 | 1 week | US16 - US20 |
| Sprint 5 | 29/04/2025 | 05/05/2025 | 2 weeks | US6, US8, US12, US14 - US15 |
| Sprint 6 | 06/05/2025 | 20/05/2025 | 2 weeks | US21 |

---

## Architecture

The application follows a layered MVC architecture.

Main packages:

```text
traineeship.management.application
├── controller
├── config
├── service
├── service.strategy
├── dao
└── model
```

### Layers

- `controller`: Handles HTTP requests and page navigation.
- `service`: Contains the business logic of the application.
- `service.strategy`: Contains interchangeable search and assignment strategies.
- `dao`: Handles communication with the database.
- `model`: Contains the domain entities.
- `config`: Contains application and security configuration.

---

## Design Patterns

The project uses the following design patterns and architectural practices:

- MVC Pattern
- Service Layer Pattern
- DAO / Repository Pattern
- Strategy Pattern
- Factory Pattern
- Role-based access control using Spring Security

The Strategy Pattern is used to support different algorithms for:

- finding suitable traineeship positions
- assigning supervising professors

The Factory Pattern is used to create the appropriate strategy based on the selected criterion.

---

## Domain Model

Main domain entities:

| Entity | Description |
|---|---|
| `User` | Represents an application user with username, password and role |
| `Role` | Enum for user roles |
| `Student` | Represents a student looking for a traineeship |
| `Company` | Represents a company offering traineeship positions |
| `Professor` | Represents a professor supervising traineeships |
| `TraineeshipPosition` | Represents a traineeship position |
| `Evaluation` | Represents an evaluation for a traineeship |
| `EvaluationType` | Enum for evaluation types |

### Entity Relationships

- A `Company` can have many `TraineeshipPosition` objects.
- A `Professor` can supervise many `TraineeshipPosition` objects.
- A `Student` can be assigned to one `TraineeshipPosition`.
- A `TraineeshipPosition` can have multiple `Evaluation` objects.
- A `User` has one `Role`.

---

## Services

### UserService

Responsible for:

- saving users
- checking whether a user already exists
- loading users for authentication

Implementation:

- `UserServiceImpl`

Collaborates with:

- `UserDAO`
- `BCryptPasswordEncoder`
- `UserDetailsService`

---

### StudentService

Responsible for:

- saving student profiles
- retrieving student profiles
- saving student logbooks

Implementation:

- `StudentServiceImpl`

Collaborates with:

- `StudentDAO`
- `TraineeshipPositionDAO`

---

### CompanyService

Responsible for:

- retrieving company profiles
- saving company profiles
- retrieving available positions
- adding traineeship positions
- retrieving assigned positions
- evaluating assigned positions
- saving evaluations
- deleting positions

Implementation:

- `CompanyServiceImpl`

Collaborates with:

- `CompanyDAO`
- `TraineeshipPositionDAO`
- `EntityManager`

---

### ProfessorService

Responsible for:

- retrieving professor profiles
- saving professor profiles
- retrieving assigned positions
- evaluating assigned positions
- saving evaluations

Implementation:

- `ProfessorServiceImpl`

Collaborates with:

- `ProfessorDAO`
- `TraineeshipPositionDAO`

---

### CommitteeService

Responsible for:

- retrieving suitable positions for applicants
- retrieving traineeship applications
- assigning positions to students
- assigning supervisors
- listing assigned traineeships
- completing assigned traineeships
- retrieving specific positions

Implementation:

- `CommitteeServiceImpl`

Collaborates with:

- `StudentDAO`
- `TraineeshipPositionDAO`
- `PositionsSearchFactory`
- `SupervisorAssignmentFactory`

---

## Controllers

### AuthController

Responsible for:

- login
- registration
- user creation

Collaborates with:

- `User`
- `UserService`

---

### StudentController

Responsible for:

- showing the student dashboard
- retrieving student profile
- saving student profile
- filling in the logbook
- saving the logbook

Collaborates with:

- `Student`
- `TraineeshipPosition`
- `StudentService`

---

### CompanyController

Responsible for:

- showing the company dashboard
- retrieving company profile
- saving company profile
- listing available positions
- showing the position creation form
- listing assigned positions
- evaluating assigned traineeships
- saving evaluations
- deleting positions

Collaborates with:

- `Company`
- `Evaluation`
- `TraineeshipPosition`
- `CompanyService`

---

### ProfessorController

Responsible for:

- showing the professor dashboard
- retrieving professor profile
- saving professor profile
- listing assigned traineeships
- evaluating assigned traineeships
- saving evaluations

Collaborates with:

- `Professor`
- `Evaluation`
- `ProfessorService`

---

### CommitteeController

Responsible for:

- showing the committee dashboard
- listing traineeship applications
- finding suitable positions
- assigning positions
- assigning supervisors
- listing assigned traineeships
- showing evaluations
- completing assigned traineeships

Collaborates with:

- `Evaluation`
- `EvaluationType`
- `TraineeshipPosition`
- `CommitteeService`

---

## DAO Layer

The DAO layer is responsible for database communication.

| DAO | Responsibility |
|---|---|
| `UserDAO` | Communication with the user table |
| `StudentDAO` | Communication with the student table |
| `CompanyDAO` | Communication with the company table |
| `ProfessorDAO` | Communication with the professor table |
| `TraineeshipPositionDAO` | Communication with the traineeship position table |
| `EvaluationDAO` | Communication with the evaluation table |

---

## Strategy Classes

### Position Search Strategies

The application supports different strategies for finding suitable traineeship positions for students.

| Class | Responsibility |
|---|---|
| `PositionsSearchStrategy` | Common interface for position search strategies |
| `SearchBasedOnInterests` | Searches positions based on student interests |
| `SearchBasedOnLocation` | Searches positions based on preferred location |
| `SearchBasedOnInterestsAndLocation` | Searches positions using both interests and location |
| `PositionsSearchFactory` | Creates the appropriate position search strategy |

---

### Supervisor Assignment Strategies

The application supports different strategies for assigning supervising professors.

| Class | Responsibility |
|---|---|
| `SupervisorAssignmentStrategy` | Common interface for supervisor assignment strategies |
| `AssignmentBasedOnInterests` | Assigns supervisor based on professor interests |
| `AssignmentBasedOnLoad` | Assigns supervisor based on professor workload |
| `SupervisorAssignmentFactory` | Creates the appropriate supervisor assignment strategy |

---

## Project Structure

```text
sb_tutorial_7_signup_signin
├── .mvn
├── .settings
├── src
│   ├── main
│   │   ├── java
│   │   │   └── traineeship
│   │   │       └── management
│   │   │           └── application
│   │   │               ├── config
│   │   │               ├── controller
│   │   │               ├── dao
│   │   │               ├── model
│   │   │               ├── service
│   │   │               └── service
│   │   │                   └── strategy
│   │   └── resources
│   │       ├── static
│   │       ├── templates
│   │       └── application.properties
│   └── test
│       └── java
├── target
├── mvnw
├── mvnw.cmd
└── pom.xml
```

---

## Database Configuration

The application uses MySQL.

Database settings can be configured in:

```text
src/main/resources/application.properties
```

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/traineeship_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

Create the database manually before running the application:

```sql
CREATE DATABASE traineeship_db;
```

---

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/your-username/your-repository-name.git
```

### 2. Open the project in Eclipse

```text
File → Import → Maven → Existing Maven Projects
```

Select the folder that contains:

```text
pom.xml
```

Then press:

```text
Finish
```

### 3. Update Maven dependencies

Right click on the project:

```text
Maven → Update Project
```

Enable:

```text
Force Update of Snapshots/Releases
```

Then press:

```text
OK
```

### 4. Configure MySQL

Update the database credentials in:

```text
src/main/resources/application.properties
```

### 5. Run the application

Find the main Spring Boot class containing:

```java
@SpringBootApplication
```

Then run:

```text
Right Click → Run As → Spring Boot App
```

or:

```text
Right Click → Run As → Java Application
```

### 6. Open the application

Go to:

```text
http://localhost:8080
```

---

## Testing

The project includes support for automated testing using:

- JUnit
- Mockito
- Spring Boot Test

Tests should cover:

- services
- controllers
- DAOs
- domain model logic
- strategy classes

---

## Evaluation Flow

The final traineeship evaluation process includes:

1. Company evaluation of the student
2. Professor evaluation of the student
3. Professor evaluation of the student and hosting company
4. Student logbook submission
5. Committee review
6. Final pass/fail completion

---

## Notes

This project was developed as part of a Software Engineering course assignment.

The development process followed a Scrum-based approach. The project was implemented through multiple sprints, with each sprint focusing on specific user stories and functionality.

The application emphasizes maintainability and extensibility through layered architecture, separation of concerns and interchangeable strategy-based assignment logic.
