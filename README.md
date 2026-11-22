# Task Management System

My solution to the [Task Management System](https://hyperskill.org/projects/423) project on Hyperskill (JetBrains Academy). **Work in progress:** stage 1 of 5 completed.

The project is part of my Java/Spring learning path. This repository contains my own solution only; the course's task descriptions are not included.

## What it does

A REST API for managing tasks, similar to a stripped-down Jira or Trello. Users register an account, then create tasks, assign them to other users, change their status and leave comments. The API is secured with Spring Security; JWT authentication follows in stage 3.

Currently implemented:

```
POST /api/accounts    # register a new user (public)
```

All other endpoints require authentication.

| # | Stage                   | Status | What I implemented                                           | Concepts                                                             |
|---|-------------------------|--------|--------------------------------------------------------------|----------------------------------------------------------------------|
| 1 | Registering users       | Done   | Registration endpoint, password hashing, protected endpoints | Spring Security, `UserDetailsService`, `PasswordEncoder`, validation |
| 2 | Creating tasks          | Open   | Creating, listing and filtering tasks                        | Spring Data JPA, entities, query methods                             |
| 3 | Authenticating with JWT | Open   | Token-based authentication                                   | JWT, stateless security                                              |
| 4 | Assigning tasks         | Open   | Assigning tasks to other users, changing task status         | Entity relationships, authorization rules                            |
| 5 | Leaving comments        | Open   | Posting and listing comments per task                        | One-to-many relations, aggregate queries                             |
## Tech stack

- Java 17+
- Spring Boot 3 (Web, Security, Data JPA, Validation, Actuator)
- Hibernate, H2 database
- Gradle

## Project structure

```
Task Management System/task/
├── src/
│   ├── resources/application.properties
│   └── taskmanagement/
│       ├── Application.java                    # Spring Boot entry point
│       ├── controller/AccountController.java   # registration endpoint
│       ├── service/AccountService.java         # registration logic
│       ├── model/Account.java                  # account entity
│       ├── repository/AccountRepository.java   # Spring Data repository
│       ├── request/AccountRequest.java         # request DTO with validation
│       ├── security/                           # SecurityConfig, UserDetailsService, user adapter
│       └── exception/                          # custom exceptions
└── test/                                       # tests provided by Hyperskill
```

The project uses Hyperskill's Gradle setup and is meant to be opened in IntelliJ IDEA with the JetBrains Academy plugin.