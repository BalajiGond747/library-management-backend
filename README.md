# Library Management System (Backend)

A backend system for managing library operations, built with **Spring Boot** and **JWT authentication**.

## Features

- User authentication with JWT
- Role-based access control (Admin, User)
- CRUD operations for books and members
- Borrow/return book logic
- Search, pagination, and sorting support

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Security (JWT)
- MySQL

## Setup Instructions

1. Clone the repo

git clone https://github.com/<your-username>/library-management-backend.git


2. Import the project in your IDE (IntelliJ / Eclipse / VS Code with Java support).

3. Update application.properties with your database config.

4. Run the application:

 mvn spring-boot:run


5. Access the API at: [http://localhost:8080](http://localhost:8080)

## Future Improvements

- [ ] Add Docker deployment  
- [ ] Unit testing with JUnit  
- [ ] CI/CD pipeline integration  
