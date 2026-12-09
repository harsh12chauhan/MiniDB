# MiniDB

MiniDB is a lightweight, console-based database management system written in Java. It is an educational project for exploring basic database concepts, including databases, tables, column definitions, and records.

## Features

- Create, list, select, and drop databases.
- Create, list, describe, and drop tables.
- Define columns with data types, nullable flags, and primary-key flags.
- Supported data types: `INT`, `STRING`, `DOUBLE`, `BOOLEAN`, and `DATE`.
- Insert records into tables and display stored records.
- Organised Java code using separate `Database`, `Table`, and `Utils` packages.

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
│   ├── Input.java
│   ├── Menu.java
│   └── Variables.java
└── MiniDB.java
```

## Requirements

- JDK 8 or later
- A terminal or command prompt

Check your Java installation:

```bash
java -version
javac -version
```

## Compile and run

Run these commands from the repository root.

### Windows PowerShell

```powershell
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out MiniDB
```

### macOS / Linux

```bash
mkdir -p out
javac -d out $(find . -name "*.java")
java -cp out MiniDB
```

## Current functionality

MiniDB provides an interactive menu for database and table management. After selecting a database, users can create tables, define columns, insert records, and view table schemas and records.

## Current limitations

- Data is stored in memory and is lost when the application exits.
- Record deletion is not implemented.
- Inserted values are not yet validated against declared data types, nullability, or primary-key constraints.
- SQL parsing and SQL query execution are not implemented.

## Purpose

MiniDB is a hands-on project for learning Java, object-oriented programming, collections, and foundational database management concepts.
