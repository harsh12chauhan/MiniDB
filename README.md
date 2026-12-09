# MiniDB

**A database system being built from the ground up in Java, with the long-term goal of becoming a usable, developer-facing product.**

MiniDB started as a way to learn how database systems work by designing and implementing one from scratch. That learning-by-building approach remains part of the project, but the destination is bigger: to develop MiniDB into an independently implemented database system that applications can connect to and use.

The long-term direction is to evolve the current standalone application into a reliable client-server database with its own engine and storage layer, a web API, client libraries, and eventually the operational capabilities expected of a deployable software product. MiniDB is not intended to be a wrapper around an existing database such as MySQL or PostgreSQL.

> **Current status:** The first working MVP is complete. It provides console-based database and table management, record operations, and file-based persistence. The MVP is a functional starting point, not a production-ready release; known bugs, validation gaps, and architectural limitations will be addressed incrementally. The client-server platform and other roadmap capabilities are planned for future releases.

**Last updated:** December 9, 2026

---

## Table of Contents

- [Current Implementation — MVP](#current-implementation--mvp)
- [Technology Stack](#technology-stack)
- [Known MVP Limitations](#known-mvp-limitations)
- [Build and Run](#build-and-run)
- [Roadmap](#roadmap)
  - [Phase 1 — Complete and Stabilize the MVP](#phase-1--complete-and-stabilize-the-mvp)
  - [Phase 2 — Architecture Refactoring and Clean Design](#phase-2--architecture-refactoring-and-clean-design)
  - [Phase 3 — Client-Server Database](#phase-3--client-server-database)
  - [Phase 4 — Connection URI and Client Integration](#phase-4--connection-uri-and-client-integration)
  - [Phase 5 — Concurrency and Multiple Clients](#phase-5--concurrency-and-multiple-clients)
  - [Phase 6 — Dockerization and Deployment](#phase-6--dockerization-and-deployment)
  - [Phase 7 — Advanced Query Engine](#phase-7--advanced-query-engine)
  - [Phase 8 — System Design, Scalability, and Reliability](#phase-8--system-design-scalability-and-reliability)
- [Testing and Quality](#testing-and-quality)
- [Final Project Goals](#final-project-goals)
- [Development Philosophy](#development-philosophy)

---

## Current Implementation — MVP

The first MVP is a working console-based application developed using Core Java. It establishes the initial database engine and provides a foundation for the next stages of product development.

### Implemented Features

- Create, list, select, and drop databases.
- Create, list, describe, and drop tables.
- Define table columns and their data types.
- Supported column data types: `INT`, `STRING`, `DOUBLE`, `BOOLEAN`, and `DATE`.
- Insert records into tables.
- Display table records.
- Delete records.
- Persist database objects using Java serialization.
- Load previously saved database information when the application starts.
- Save database information when the application exits.
- Custom exception classes for database-related errors.
- Object-oriented domain models for databases, tables, and columns.

## Technology Stack

- **Language:** Java
- **Core concepts:** Core Java, object-oriented programming, exception handling
- **Collections:** Java Collections Framework
- **Persistence:** Java IO and object serialization
- **Date and time:** `LocalDateTime`
- **Version control:** Git and GitHub

## Known MVP Limitations

The MVP is functional, but it is not yet ready for production use. The following gaps are known areas of engineering work as MiniDB moves toward a more reliable product:

- Database persistence needs a configurable and reliable storage location.
- Data is currently saved primarily during normal application shutdown.
- Column data types and constraints are not fully enforced.
- Primary-key and nullability constraints need proper implementation.
- Record deletion is not yet fully primary-key-aware.
- Duplicate table names need to be prevented.
- Database and table name handling needs consistent case-insensitive behavior.
- Input validation and error handling need improvement.
- Automated tests are not yet comprehensive.
- The current application is designed for a single console user.

---

## Build and Run

### Requirements

- JDK 11 or later
- Terminal or command prompt

Verify your Java installation:

```bash
java -version
javac -version
```

### Configure the data file path

Before running MiniDB, open `Utils/File.java` and update the `filePath` constant to a valid writable location on your machine. The current implementation uses a machine-specific Windows path. Ensure that the parent directory exists; automatic directory creation is planned but is not yet available.

### Compile and run

Run the commands from the repository root.

**Windows Command Prompt (CMD)**

```cmd
if not exist out mkdir out
if exist sources.txt del sources.txt
for /r %f in (*.java) do @echo %f >> sources.txt
javac -d out @sources.txt
java -cp out MiniDB
del sources.txt
```

**macOS / Linux**

```bash
mkdir -p out
javac -d out $(find . -name "*.java")
java -cp out MiniDB
```

---

# Roadmap

The roadmap describes the planned evolution of MiniDB from its working MVP into a reliable client-server database product. Each phase builds on the capabilities and engineering improvements delivered in the previous phase. Features listed under the current MVP are implemented; roadmap items are planned and should not be considered available yet.

## Phase 1 — Complete and Stabilize the MVP

**Priority: Immediate**

Before introducing networking or multiple clients, the existing database engine must have correct behavior, reliable validation, and a maintainable internal structure.

### 1.1 Data Validation and Constraints

- Validate database, table, and column names.
- Prevent duplicate database and table names.
- Enforce column data types during record insertion.
- Implement primary-key constraints.
- Prevent duplicate primary-key values.
- Implement nullable and non-nullable columns.
- Validate the number of values against the table schema.
- Handle invalid and missing values.
- Implement consistent database and table name comparisons.
- Add appropriate domain-specific exceptions.

### 1.2 Record Management Improvements

- Implement primary-key-aware record deletion.
- Add record update functionality.
- Validate records before insertion and modification.
- Ensure invalid operations do not corrupt stored data.
- Separate record validation from record storage operations.

### 1.3 Persistence Improvements

- Replace hard-coded file paths with configurable storage locations.
- Automatically create required storage directories.
- Improve startup and shutdown persistence behavior.
- Handle corrupted or incompatible storage files.
- Introduce serialization version management using `serialVersionUID`.
- Restore generated IDs correctly after loading persisted data.
- Improve error reporting for file operations.
- Add persistence and recovery tests.

### 1.4 Input and Error Handling

- Improve console input validation.
- Handle invalid numeric, boolean, and date inputs.
- Avoid application crashes caused by invalid user input.
- Provide meaningful error messages.
- Separate user-facing errors from internal implementation exceptions.

## Phase 2 — Architecture Refactoring and Clean Design

**Priority: After MVP stabilization**

Refactor the implementation into clearly separated layers with well-defined responsibilities.

### Target Architecture

- **Presentation Layer:** Console interface and user interaction.
- **Controller Layer:** Coordinates incoming operations.
- **Service Layer:** Contains database business logic.
- **Domain Layer:** Database, table, column, and record models.
- **Storage Layer:** Handles file operations and persistence.
- **Exception Layer:** Contains custom exceptions and error definitions.

### Architecture Improvements

- Separate business logic from console input and output.
- Avoid direct access to mutable internal collections.
- Use interfaces where abstraction is useful.
- Apply encapsulation and separation of concerns.
- Reduce tight coupling between components.
- Establish clear boundaries between the database engine and its interfaces.
- Make storage implementation replaceable without rewriting business logic.

### Object-Oriented Design and Low-Level Design

Apply and practice:

- SOLID principles.
- DRY and separation of concerns.
- Composition over inheritance where appropriate.
- Programming to interfaces.
- Dependency injection.
- High cohesion and low coupling.
- Appropriate use of immutable objects.
- Proper responsibility assignment to classes.

### Design Patterns

Introduce patterns when they solve an actual design problem:

- Factory Pattern.
- Strategy Pattern.
- Builder Pattern.
- Repository Pattern.
- Singleton Pattern, only where justified.
- Adapter Pattern.
- Observer Pattern, where useful.
- Template Method Pattern.
- Dependency Injection.

The objective is not to use every design pattern, but to understand when and why each pattern is appropriate.

## Phase 3 — Convert MiniDB into a Client-Server Database

**Priority: After architecture refactoring**

Transform MiniDB from a standalone console application into a long-running database server that applications can communicate with over a network.

### Planned Technology Stack

- Java for the database engine.
- Spring Boot for the server-side web API.
- REST APIs for client-server communication.
- JSON for request and response payloads.

### Server Responsibilities

- Start and maintain a running database server.
- Accept incoming client requests.
- Identify the requested database.
- Validate database operations.
- Execute queries and database operations through the database engine.
- Return structured responses.
- Handle errors consistently.
- Expose server health and readiness information.
- Support graceful server shutdown.

### Planned API Features

- Database creation, listing, selection, and deletion.
- Table creation, listing, description, and deletion.
- Record insertion, retrieval, updating, and deletion.
- Schema and constraint validation.
- Filtering and sorting records.
- Structured error responses.
- Health-check endpoints.

The existing console interface can remain available as an administrative interface while the REST API becomes another way to interact with the same database engine.

## Phase 4 — Connection URI and Client Integration

**Priority: After REST API implementation**

Introduce a documented connection URI format for MiniDB.

Example:

```text
minidb://username:password@localhost:8080/my_database
```

The URI is intended to identify the server address, port, credentials, and target database. Credential handling and secure transport will need to be designed before production use.

### Planned Client Support

**Java Client**

- Create a Java client library for connecting to MiniDB.
- Parse and validate MiniDB connection URIs.
- Send requests to the MiniDB server.
- Support database operations through convenient Java methods.
- Handle connection errors and request timeouts.

**Node.js Client**

- Create a Node.js client package.
- Connect to MiniDB using its connection URI.
- Support database and record operations.
- Handle API responses and errors.

### Compatibility Considerations

- MiniDB will initially use its own HTTP/JSON API.
- A custom connection URI does not automatically provide JDBC compatibility.
- A JDBC driver can be considered as a separate future milestone.
- A custom TCP-based communication protocol may also be explored later.

## Phase 5 — Concurrency and Multiple Client Support

**Priority: After learning Core Java concurrency**

Enable multiple applications and users to interact with the same MiniDB server safely. This phase will apply Java multithreading and concurrency concepts.

### Planned Features

- Handle concurrent client requests.
- Thread-safe database operations.
- Synchronization of shared resources.
- Safe concurrent reads and writes.
- Prevent race conditions.
- Handle deadlocks and contention.
- Atomic operations.
- Concurrent data structures where appropriate.
- Connection and request management.
- Safe persistence during concurrent operations.

### Advanced Database Behavior

- Define transaction boundaries.
- Explore transaction isolation.
- Prevent inconsistent data updates.
- Design safe write operations.
- Handle simultaneous modifications to the same records.

The concurrency model will be designed deliberately rather than adding synchronization everywhere. Correctness and data integrity will be the primary goals.

## Phase 6 — Dockerization and Deployment

**Priority: After the server and client architecture is stable**

Package MiniDB as a Docker image so other applications can run it as a database service.

### Planned Features

- Create a Dockerfile for MiniDB.
- Build a Docker image containing the MiniDB server.
- Configure server port and storage directory through environment variables.
- Use Docker volumes for persistent database files.
- Add container health checks.
- Run the application using a non-root user.
- Configure restart behavior.
- Create Docker Compose configuration for MiniDB and backend applications.
- Test persistence across container restarts and recreation.
- Publish versioned Docker images to Docker Hub.

### Example Deployment Goal

A backend application should be able to connect to MiniDB using the Docker network service name:

```text
minidb://username:password@minidb:8080/my_database
```

The database's persistent files will be stored in a mounted Docker volume rather than being tied to the container's writable filesystem.

## Phase 7 — Advanced Query Engine and Database Features

**Priority: After core server functionality**

Expand MiniDB's query capabilities and internal database functionality.

### Planned Features

- SQL-like query language.
- Query parsing and validation.
- Query execution engine.
- Filtering and sorting.
- Aggregation and grouping.
- Indexing mechanisms.
- Primary and secondary indexes.
- Query optimization experiments.
- Transaction management.
- More advanced schema constraints.

These features will help MiniDB move closer to the internal behavior of conventional database management systems.

## Phase 8 — System Design, Scalability, and Reliability

**Priority: Final advanced phase**

Once the database engine, REST API, concurrency model, and multiple-client support are stable, explore distributed system design and production-style infrastructure.

### Planned System Design Concepts

- Load balancing.
- API gateways.
- Rate limiting.
- Messaging queues.
- Asynchronous processing.
- Distributed caching.
- Service discovery.
- Health checks and monitoring.
- Logging and metrics.
- Fault tolerance.
- Retry mechanisms.
- Circuit breakers.
- Horizontal scaling.
- High availability.
- Backup and recovery strategies.
- Replication and distributed storage experiments.

These concepts will be introduced based on actual architectural requirements rather than added simply for the sake of using more technologies.

---

## Testing and Quality

Testing will be introduced progressively throughout development.

### Planned Testing

- Unit testing for domain and service classes.
- Validation and exception tests.
- Integration tests for database operations.
- Persistence and recovery tests.
- REST API tests.
- Java client integration tests.
- Node.js client integration tests.
- Concurrent request tests.
- Docker deployment tests.
- End-to-end tests.

---

## Product Vision and Goals

The long-term goal is to deliver MiniDB as a small, independently implemented database system that developers can run, connect to, and integrate into their applications. The product is intended to provide:

- Database engine fundamentals.
- Core Java and advanced Java concepts.
- Object-oriented programming and SOLID principles.
- Low-level design and design patterns.
- Reliable data storage and persistence.
- REST API development using Spring Boot.
- Java and Node.js client integration.
- Connection URI design.
- Docker containerization and deployment.
- Multithreading and concurrency.
- System design and scalability.
- Testing, maintainability, and reliability.

## Development Philosophy

**Start with a working engine. Make it correct and reliable. Build a clean architecture around it. Then expose it to applications, support multiple clients, and strengthen deployment and operational capabilities.**

MiniDB is being developed with a product mindset: prioritize correctness, data integrity, maintainability, usability, and clear behavior over adding features or technologies for their own sake. Learning database internals and software engineering is an important part of the process, but the intended outcome is a usable product—not just a demonstration project.

The current MVP is an important first milestone, not the finish line. MiniDB is not yet a replacement for established production databases such as MySQL, PostgreSQL, or Oracle; reaching a dependable product standard will require continued implementation, testing, and validation.
