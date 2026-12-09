# Expense Tracker – Spring Boot REST API

A backend application developed using **Java and Spring Boot** to manage and track daily expenses through RESTful web services. The project demonstrates backend development concepts, layered application architecture, database integration, and API testing.

## Overview

The Expense Tracker application provides a structured way to manage expense records. It uses Spring Boot to expose REST APIs and follows a layered architecture to separate request handling, business logic, and database operations.

This project was developed to gain practical experience in Java backend development, Spring Boot, REST API implementation, and database connectivity.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM and entity management |
| Maven | Dependency management and build automation |
| MySQL / Configured Database | Data persistence |
| Postman | REST API testing |
| Eclipse IDE | Development environment |

## Key Features

- **Expense Management:** Create and manage expense records.
- **RESTful APIs:** Expose application functionality through HTTP endpoints.
- **CRUD Operations:** Implement create, retrieve, update, and delete operations for expense records.
- **Layered Architecture:** Separate controller, service, repository, and model components.
- **Database Integration:** Manage persistent data using Spring Data JPA.
- **API Testing:** Test API requests and responses using Postman.

## Expense Details

The Expense Tracker maintains information such as:

- Expense ID
- Title
- Description
- Amount
- Category
- Payment Mode
- Expense Date
- Merchant Name
- Location

## Project Architecture

The application follows a layered architecture to maintain separation of concerns.

```text
expenseTracker/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/vcube/expensetracker/
│       │       │
│       │       ├── ExpensetrackerApplication.java
│       │       │
│       │       ├── controller/
│       │       │   └── ExpenseController.java
│       │       │
│       │       ├── service/
│       │       │   └── ExpenseTrackerService.java
│       │       │
│       │       ├── repo/
│       │       │   └── ExpenseTrackerRepo.java
│       │       │
│       │       └── model/
│       │           └── ExpenseTracker.java
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
└── README.md
```

## Application Layers

| Layer | Responsibility |
|---|---|
| Controller | Handles incoming HTTP requests and API responses. |
| Service | Contains business logic and application operations. |
| Repository | Interacts with the database using Spring Data JPA. |
| Model | Defines the expense entity and its properties. |

## Getting Started

### Prerequisites

Make sure the following tools are installed:

- Java JDK
- Eclipse IDE
- Apache Maven
- Postman
- A configured relational database

### 1. Clone the Repository

```bash
git clone https://github.com/sripallavidevalaraju1406/Sprigboot-project.git
```

### 2. Navigate to the Project

```bash
cd Sprigboot-project/expenseTracker
```

### 3. Import into Eclipse

1. Open Eclipse IDE.
2. Select **File → Import**.
3. Choose **Existing Maven Projects**.
4. Browse to the `expenseTracker` directory.
5. Select the project and click Finish.
6. Allow Maven to download the required dependencies.

### 4. Configure the Database

Update the database connection details in:

`src/main/resources/application.properties`

Configure the datasource URL, username, password, and JPA settings according to your database configuration.

### 5. Run the Application

Run `ExpensetrackerApplication.java` as a Spring Boot application.

The application will start on the configured server port (Spring Boot default: `8080`).

Base URL:

```text
http://localhost:8080
```

## API Testing with Postman

Postman is used to send HTTP requests to the application and verify API responses.

The API can be tested using the following HTTP methods, depending on the controller mappings:

| HTTP Method | Operation |
|---|---|
| POST | Create an expense |
| GET | Retrieve expense records |
| PUT | Update an expense |
| DELETE | Delete an expense |

Use the configured endpoint URLs and request bodies when testing the APIs.

## Learning Outcomes

Through this project, I gained practical experience in:

- Developing backend applications using Java and Spring Boot.
- Building RESTful APIs and understanding HTTP methods.
- Implementing layered architecture.
- Working with Spring Data JPA and repository interfaces.
- Managing dependencies using Maven.
- Testing API functionality using Postman.
- Understanding the interaction between application layers and database operations.

## Future Enhancements

- Implement request validation and centralized exception handling.
- Introduce pagination and sorting for expense records.
- Add category-wise and monthly expense summaries.
- Develop a frontend interface for better user interaction.
- Implement user authentication and authorization.

## Author

**Sri Pallavi Devalaraju**

Java Developer | Spring Boot | Backend Development

- GitHub: [sripallavidevalaraju1406](https://github.com/sripallavidevalaraju1406)
- LinkedIn: [Sri Pallavi Devalaraju](https://www.linkedin.com/in/sri-pallavi-devalaraju-ba55a2249/)

---

*This project was developed as part of my hands-on learning journey in Java and Spring Boot backend development.*
