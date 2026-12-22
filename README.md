# Gym CRM - Spring Core

A small gym management application written as an EPAM training task. It practises
the core of Spring without Spring Boot: dependency injection, annotation-based
configuration and bean post-processing.

## Features

- Create, update, delete and find trainees
- Create, update and find trainers
- Create and find trainings
- Unique usernames (`John.Smith`, `John.Smith1`, ...) and random passwords
- In-memory storage, filled from a text file on startup

## Technology

Java 17, Spring Context 6, SLF4J, JUnit 5, Maven

## Structure

| Package   | Purpose                                                        |
|-----------|----------------------------------------------------------------|
| `config`  | Spring configuration                                           |
| `model`   | Trainee, Trainer, Training                                     |
| `storage` | In-memory storage and `StorageInitializer`, which loads the data |
| `dao`     | Access to the storage                                          |
| `service` | Business logic                                                 |
| `facade`  | `GymFacade`, a single entry point to the services              |

Initial data is in `src/main/resources/initial-data.txt`. The file name is set in
`application.properties`.

## Run

Run `org.example.Main` from your IDE. To run the tests:

```bash
mvn test
```
