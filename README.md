# MiniDB

MiniDB is a lightweight database management system implemented in Java, with a console-based MVP supporting database and table management, record operations, and file-based persistence.

The project is progressing toward a standalone database engine with a client-server architecture, REST API, and application client libraries.

> **Status:** Working MVP. Core functionality is available; validation, persistence reliability, architecture, and broader testing are ongoing areas of improvement. Client-server and advanced capabilities are planned.

## Features

- Database and table lifecycle operations.
- Column definitions with `INT`, `STRING`, `DOUBLE`, `BOOLEAN`, and `DATE` types.
- Record insertion, display, and deletion.
- File-based persistence using Java object serialization.
- Custom database exceptions and object-oriented domain models.

## Technology

- Java
- Java Collections Framework
- Java IO and object serialization
- `LocalDateTime`
- Git

## Getting Started

### Requirements

- JDK 11+
- Command Prompt or terminal

Check Java:

```bash
java -version
javac -version
```

### Configure storage

Update the `filePath` constant in `Utils/File.java` to a writable location on your machine. Ensure its parent directory exists.

### Compile and run

From the repository root:

**Windows CMD**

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

## Current Limitations

- Storage path is hard-coded and must be configured manually.
- Persistence is primarily performed during normal application shutdown.
- Data types, primary keys, and nullability constraints are not fully enforced.
- Record deletion is not yet based on a declared primary key.
- Duplicate table names and consistent case-insensitive handling need improvement.
- Validation, error handling, and automated test coverage need further work.
- The current interface is single-user and console-based.

## Future Scope

MiniDB is intended to evolve from a console-based prototype into a standalone database system with application-facing connectivity. Planned long-term capabilities include:

- **Engine:** stronger schema enforcement, query parsing/execution, indexing, and query optimization.
- **Storage:** configurable storage backends, safer persistence, backup/recovery, and data integrity mechanisms.
- **Server:** a client-server mode exposing database operations through a Spring Boot REST API.
- **Connectivity:** a documented connection URI and Java/Node.js client libraries; JDBC compatibility may be explored separately.
- **Concurrency:** multi-client access, synchronization, and transaction support with defined consistency guarantees.
- **Deployment:** Docker-based packaging, environment-driven configuration, and persistent volumes.
- **Operations:** logging, metrics, health checks, graceful shutdown, and resilience features.
- **Scale:** investigate replication, high availability, and distributed operation after core engine guarantees are established.

These are future objectives, not implemented features or committed release guarantees.

## Roadmap

The following milestones outline planned development; they are not current features.

### 1. MVP Stabilization

- Validate names, schemas, value counts, and data types.
- Enforce primary-key and nullability constraints.
- Add record updates and primary-key-based deletion.
- Improve persistence configuration, recovery, and serialization compatibility.
- Strengthen input handling, exceptions, and automated tests.

### 2. Architecture

- Separate presentation, service, domain, and storage responsibilities.
- Decouple business logic from console I/O.
- Improve encapsulation and reduce shared mutable state.
- Introduce replaceable storage abstractions and interfaces where appropriate.
- Apply SOLID principles and design patterns based on concrete needs.

### 3. Client-Server API

- Run MiniDB as a server.
- Expose database, table, and record operations through a Spring Boot REST API.
- Use JSON requests and structured responses.
- Add health/readiness endpoints and graceful shutdown.
- Retain the console interface as a possible administrative client.

### 4. Client Libraries and Connectivity

- Define a MiniDB connection URI.
- Develop Java and Node.js client libraries.
- Handle request timeouts, connection errors, and API responses.
- Consider JDBC compatibility as a separate milestone; a custom URI alone does not provide JDBC support.

### 5. Concurrency and Transactions

- Support concurrent client requests safely.
- Protect shared state and persistence operations.
- Address race conditions, contention, and deadlocks.
- Define transaction boundaries and explore isolation and atomicity.

### 6. Packaging and Deployment

- Provide a Docker image and Docker Compose configuration.
- Configure ports and storage through environment variables.
- Use persistent volumes, health checks, and a non-root container user.
- Test restart/recreation behavior and consider publishing versioned images.

### 7. Query Engine and Database Capabilities

- Add query parsing and execution.
- Support filtering, sorting, aggregation, and grouping.
- Explore indexing, query planning, and optimization.
- Extend schema constraints and transaction management.

### 8. Reliability and Scalability

- Add observability through logs, metrics, and health checks.
- Explore backup/recovery, fault tolerance, retries, and rate limiting.
- Investigate replication, high availability, and scaling when justified by the architecture.

## Testing

Planned test coverage includes:

- Unit tests for domain and service logic.
- Validation and exception scenarios.
- Persistence and recovery.
- API and client integration.
- Concurrent operations.
- Docker and end-to-end workflows.

## Direction

MiniDB aims to become a compact, independently implemented database system with reliable storage, a maintainable engine, and application-facing connectivity. Development prioritizes correctness, data integrity, and a sound foundation before expanding functionality.

It is an early-stage project and is not currently intended as a replacement for established production databases such as MySQL or PostgreSQL.
