# Voting Application Backend

A backend application developed using Java, Spring Boot, Spring Data JPA, and MySQL to manage the complete voting process through REST APIs.

Overview

This project is designed to handle core voting operations, including voter registration, candidate registration, vote casting, and election result declaration. The system ensures that each registered voter can cast only one vote, helping maintain the integrity of the voting process.

The application follows a layered architecture and uses Spring Data JPA for database operations. All functionalities are exposed through REST APIs and can be integrated with any frontend application.

Features

- Voter Registration and Management
- Candidate Registration and Management
- Vote Casting
- One Voter Can Cast Only One Vote
- Election Result Declaration
- Data Validation and Exception Handling
- REST API Based Architecture
- MySQL Database Integration

Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

Modules

Voter Management

- Register new voters
- Manage voter information

Candidate Management

- Register candidates
- Manage candidate details

Voting Management

- Cast votes
- Prevent duplicate voting
- Maintain voter and candidate relationships

Election Result Management

- Calculate vote counts
- Declare election results
- Identify the winning candidate based on recorded votes

Project Structure

The application is organized into Controller, Service, Repository, DTO, and Entity layers to maintain clean code and separation of responsibilities.

Future Enhancements

Additional features such as authentication, role-based access control, admin pannel, election scheduling, and advanced result analytics are planned for future releases.

Author

Prince Gupta
B.Tech (Information Technology)
Java Backend Developer
