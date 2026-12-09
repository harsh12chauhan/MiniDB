# MiniDB

MiniDB is a lightweight, menu-driven database management system built with Java. It is a learning project that implements core database operations in memory, with file-based persistence using Java object serialization.

## Features

### Database management
- Create and list databases.
- Select the active database and display the currently selected database.
- Drop databases, with database-name comparisons handled case-insensitively in the relevant operations.
- Reject blank database names and names containing spaces.

### Table management
- Create, list, describe, and drop tables within the selected database.
- Define columns with a name, data type, nullable flag, and primary-key flag.
- Supported column types: `INT`, `STRING`, `DOUBLE`, `BOOLEAN`, and `DATE`.

### Record management
- Insert records by entering a value for each column.
- Display table records.
- Delete a record by matching the value in the table's first column.

### Data persistence
- Load saved database objects when the application starts.
- Save database objects when the application exits.
- Persistence is implemented with Java `ObjectInputStream` and `ObjectOutputStream`.

## Project structure

```text
MiniDB/
├── Database/
│   ├── Database.java
│   └── DatabaseService.java
├── Table/
│   ├── Column.java
│   ├── DataType.java
│   ├── Table.java
│   └── TableService.java
├── Utils/
│   ├── BaseFields.java
│   ├── File.java
│   ├── Input.java
│   ├── Menu.java
│   └── Variables.java
└── MiniDB.java
```

## Requirements

- JDK 11 or later
- Terminal or command prompt

Verify your Java installation:

```bash
java -version
javac -version
```

## Configure the data file path

Before running MiniDB on your machine, open `Utils/File.java` and update the `filePath` constant.

The current source code uses a machine-specific Windows path:

```java
private static final String filePath = "A:\\Java\\MiniDB\\src\\Data\\minidb_data.txt";
```

Change it to a valid writable location on your computer. Make sure the parent directory exists; the application currently does not create missing directories automatically.

## Compile and run

Run the commands from the repository root.

### Windows Command Prompt (CMD)

```cmd
if not exist out mkdir out
for /r %f in (*.java) do @echo %f >> sources.txt
javac -d out @sources.txt
java -cp out MiniDB
 del sources.txt
```

### macOS / Linux

```bash
mkdir -p out
javac -d out $(find . -name "*.java")
java -cp out MiniDB
```

## Current limitations

- The data-file location is hard-coded and must be configured for each environment.
- Data is saved on normal application exit; there is no automatic save after every operation.
- Column data types, nullable settings, and primary-key flags are recorded as metadata but are not yet enforced when inserting rows.
- Record deletion uses the first column's value as the row identifier; primary-key constraints are not enforced.
- Table-name uniqueness is not checked when creating a table.
- SQL parsing and SQL query execution are not implemented; operations are performed through the interactive menu.
- This is an educational project, not a production-ready database.

## Learning goals

MiniDB is intended as a hands-on way to explore Java, object-oriented programming, collections, data modelling, CRUD-style operations, and basic persistence.

## Future Scope and Planned Improvements

MiniDB currently provides basic database and table management, record operations, and file-based persistence. The following improvements are planned for future versions.

### 1. Persistence and Data Reliability

- Replace the hard-coded data-file path with a configurable, platform-independent storage location.
- Automatically create missing data directories.
- Improve save/load error handling and distinguish first-run behavior from corrupted data.
- Introduce safer file-writing strategies, backups, and a defined autosave policy.
- Add serialization versioning and explicit `serialVersionUID` values.
- Restore unique ID generation correctly after application restarts.
- Add validation and safeguards when loading persisted data.

### 2. Schema and Data Integrity

- Enforce column data types during record insertion and updates.
- Enforce nullable and primary-key constraints.
- Prevent duplicate column and table names.
- Validate column definitions and record value counts.
- Support reliable primary-key-based record identification.
- Define consistent handling of date values and null values.

### 3. CRUD Improvements

- Implement record update operations.
- Improve record deletion using the declared primary key.
- Introduce a dedicated row representation and consider typed values.
- Ensure all CRUD operations preserve schema constraints.

### 4. Architecture and Code Quality

- Separate the console interface, domain model, business services, and storage layer.
- Replace global mutable application state with a controlled application context.
- Separate console input/output from business logic.
- Introduce a persistence abstraction to make storage implementations replaceable.
- Improve encapsulation and prevent uncontrolled modification of internal collections.
- Follow standard Java package and naming conventions.
- Introduce meaningful application and domain exceptions.

### 5. Testing and Build Automation

- Introduce JUnit-based unit and integration tests.
- Add automated tests for database, table, and record operations.
- Test persistence across application restarts.
- Test invalid input, duplicate values, and corrupted data files.
- Introduce Maven or Gradle for standardized project builds and test execution.

### 6. Query Engine

- Introduce a SQL-like command parser and execution engine.
- Support conditional record filtering using `WHERE`.
- Implement sorting using `ORDER BY` and result limits using `LIMIT`.
- Add aggregate and grouping operations.
- Support update and delete operations using query conditions.

### 7. Advanced Database Features

- Introduce indexing for faster record lookup.
- Explore transaction management and rollback.
- Investigate write-ahead logging for improved crash recovery.
- Support CSV import and export.
- Add query execution diagnostics and basic query-plan information.

These improvements will be implemented incrementally in future versions. MiniDB is an educational project intended to explore database internals and Core Java concepts; it is not intended to replace production database systems.

