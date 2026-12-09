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
